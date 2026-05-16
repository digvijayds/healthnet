import { useState, useEffect } from 'react';
import Card from '../../components/ui/Card.jsx';
import { CaseAPI } from '../../api/endpoints.js';
import Loading from '../../components/common/Loading.jsx';
import { useAuth } from '../../context/AuthContext.jsx';

export default function ViewTreatment(){
  const { user } = useAuth();
  const [cases, setCases] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [selectedCase, setSelectedCase] = useState(null);

  useEffect(() => {
    if (!user?.citizenId) {
      setError('Citizen information not available');
      setLoading(false);
      return;
    }
    
    CaseAPI.listByCitizen(user.citizenId)
      .then(data => {
        setCases(data);
        setError(null);
      })
      .catch(err => {
        console.error('Error fetching cases:', err);
        setError(err?.response?.data?.message || 'Failed to load treatments');
      })
      .finally(() => setLoading(false));
  }, [user?.citizenId]);

  if (loading) return <Loading/>;
  if (error) return <Card><p className="text-red-600">{error}</p></Card>;

  const myCases = cases?.content || [];

  return (
    <div className="space-y-6">
      <h1 className="text-2xl font-bold">My Treatments</h1>
      
      {myCases.length === 0 ? (
        <Card>
          <div className="text-center py-8">
            <p className="text-slate-600">No treatment records found.</p>
          </div>
        </Card>
      ) : (
        <div className="grid gap-6">
          {myCases.map(c => (
            <Card key={c.id} className="cursor-pointer hover:shadow-lg transition-shadow" onClick={() => setSelectedCase(c)}>
              <div className="grid grid-cols-1 md:grid-cols-4 gap-4">
                <div>
                  <p className="text-xs uppercase tracking-wide text-slate-500">Disease</p>
                  <p className="mt-1 font-semibold text-slate-900">{c.disease}</p>
                </div>
                <div>
                  <p className="text-xs uppercase tracking-wide text-slate-500">Doctor</p>
                  <p className="mt-1 text-slate-900">{c.doctorName || 'Dr. Unknown'}</p>
                </div>
                <div>
                  <p className="text-xs uppercase tracking-wide text-slate-500">Status</p>
                  <p className="mt-1 font-semibold">
                    <span className={`px-2 py-1 rounded text-xs ${
                      c.status === 'OPEN' ? 'bg-red-100 text-red-700' :
                      c.status === 'UNDER_TREATMENT' ? 'bg-yellow-100 text-yellow-700' :
                      'bg-green-100 text-green-700'
                    }`}>
                      {c.status.replace('_', ' ')}
                    </span>
                  </p>
                </div>
                <div>
                  <p className="text-xs uppercase tracking-wide text-slate-500">Date</p>
                  <p className="mt-1 text-slate-900">{c.diagnosisDate}</p>
                </div>
              </div>
            </Card>
          ))}
        </div>
      )}

      {selectedCase && (
        <Card title="Treatment Details">
          <div className="space-y-4 max-w-3xl">
            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div className="rounded-lg border p-4 bg-slate-50">
                <p className="text-xs uppercase tracking-wide text-slate-500">Disease Type</p>
                <p className="mt-2 font-semibold text-slate-900">{selectedCase.diseaseType || 'Not specified'}</p>
              </div>
              <div className="rounded-lg border p-4 bg-slate-50">
                <p className="text-xs uppercase tracking-wide text-slate-500">Doctor Name</p>
                <p className="mt-2 font-semibold text-slate-900">{selectedCase.doctorName || 'Unknown'}</p>
              </div>
            </div>

            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div className="rounded-lg border p-4 bg-slate-50">
                <p className="text-xs uppercase tracking-wide text-slate-500">Diagnosis Date</p>
                <p className="mt-2 text-slate-900">{selectedCase.diagnosisDate}</p>
              </div>
              <div className="rounded-lg border p-4 bg-slate-50">
                <p className="text-xs uppercase tracking-wide text-slate-500">Treatment Status</p>
                <p className="mt-2">
                  <span className={`px-3 py-1 rounded text-sm font-semibold ${
                    selectedCase.status === 'OPEN' ? 'bg-red-100 text-red-700' :
                    selectedCase.status === 'UNDER_TREATMENT' ? 'bg-yellow-100 text-yellow-700' :
                    'bg-green-100 text-green-700'
                  }`}>
                    {selectedCase.status.replace('_', ' ')}
                  </span>
                </p>
              </div>
            </div>

            <div className="rounded-lg border p-4">
              <p className="text-xs uppercase tracking-wide text-slate-500 mb-2">Diagnosis / Symptoms</p>
              <p className="text-slate-900 whitespace-pre-wrap">{selectedCase.diagnosis || 'No details provided'}</p>
            </div>

            <button onClick={() => setSelectedCase(null)} className="mt-4 px-4 py-2 bg-slate-200 rounded hover:bg-slate-300">
              Close
            </button>
          </div>
        </Card>
      )}
    </div>
  );
}
