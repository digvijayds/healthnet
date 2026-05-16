import { useState, useEffect } from 'react';
import Card from '../../components/ui/Card.jsx';
import Input from '../../components/ui/Input.jsx';
import Button from '../../components/ui/Button.jsx';
import useFetch from '../../hooks/useFetch.js';
import { CitizenAPI } from '../../api/endpoints.js';
import Loading from '../../components/common/Loading.jsx';

export default function CitizenSearch(){
  const [searchTerm, setSearchTerm] = useState('');
  const [selectedCitizen, setSelectedCitizen] = useState(null);
  const { data: citizens, loading } = useFetch(() => CitizenAPI.list(0), []);

  const filteredCitizens = (citizens?.content || []).filter(c =>
    !searchTerm || 
    (c.fullName && c.fullName.toLowerCase().includes(searchTerm.toLowerCase())) ||
    (c.id && c.id.toString().includes(searchTerm))
  );

  if (loading) return <Loading/>;

  return (
    <div className="space-y-6">
      <h1 className="text-2xl font-bold">Find Citizen</h1>
      
      <Card>
        <Input
          label="Search by name or ID"
          placeholder="Enter citizen name or ID..."
          value={searchTerm}
          onChange={(e) => setSearchTerm(e.target.value)}
        />
      </Card>

      {filteredCitizens.length === 0 ? (
        <Card>
          <div className="text-center py-8">
            <p className="text-slate-600">{searchTerm ? 'No citizens found.' : 'Start searching to find citizens.'}</p>
          </div>
        </Card>
      ) : (
        <div className="grid gap-4">
          {filteredCitizens.map(c => (
            <Card
              key={c.id}
              className="cursor-pointer hover:shadow-lg transition-shadow"
              onClick={() => setSelectedCitizen(c)}
            >
              <div className="flex items-center justify-between">
                <div>
                  <h3 className="font-semibold text-slate-900">{c.fullName || `Citizen ${c.id}`}</h3>
                  <p className="text-sm text-slate-600">ID: {c.id} • {c.status || 'UNKNOWN'}</p>
                </div>
                <span className="text-sm text-slate-500">{c.phone || 'N/A'}</span>
              </div>
            </Card>
          ))}
        </div>
      )}

      {selectedCitizen && (
        <Card title="Citizen Profile">
          <div className="space-y-4 max-w-3xl">
            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div className="rounded-lg border p-4 bg-slate-50">
                <p className="text-xs uppercase tracking-wide text-slate-500">Citizen ID</p>
                <p className="mt-2 font-semibold text-slate-900">{selectedCitizen.id}</p>
              </div>
              <div className="rounded-lg border p-4 bg-slate-50">
                <p className="text-xs uppercase tracking-wide text-slate-500">Full Name</p>
                <p className="mt-2 text-slate-900">{selectedCitizen.fullName}</p>
              </div>
            </div>

            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div className="rounded-lg border p-4 bg-slate-50">
                <p className="text-xs uppercase tracking-wide text-slate-500">Phone</p>
                <p className="mt-2 text-slate-900">{selectedCitizen.phone || 'N/A'}</p>
              </div>
              <div className="rounded-lg border p-4 bg-slate-50">
                <p className="text-xs uppercase tracking-wide text-slate-500">Address</p>
                <p className="mt-2 text-slate-900">{selectedCitizen.address || 'N/A'}</p>
              </div>
            </div>

            <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
              <div className="rounded-lg border p-4 bg-slate-50">
                <p className="text-xs uppercase tracking-wide text-slate-500">DOB</p>
                <p className="mt-2 text-slate-900">{selectedCitizen.dob || 'N/A'}</p>
              </div>
              <div className="rounded-lg border p-4 bg-slate-50">
                <p className="text-xs uppercase tracking-wide text-slate-500">Gender</p>
                <p className="mt-2 text-slate-900">{selectedCitizen.gender || 'N/A'}</p>
              </div>
              <div className="rounded-lg border p-4 bg-slate-50">
                <p className="text-xs uppercase tracking-wide text-slate-500">Blood Group</p>
                <p className="mt-2 text-slate-900">{selectedCitizen.healthProfile?.bloodGroup || 'N/A'}</p>
              </div>
            </div>

            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div className="rounded-lg border p-4 bg-slate-50">
                <p className="text-xs uppercase tracking-wide text-slate-500">Allergies</p>
                <p className="mt-2 text-slate-900">{selectedCitizen.healthProfile?.allergies || 'None reported'}</p>
              </div>
              <div className="rounded-lg border p-4 bg-slate-50">
                <p className="text-xs uppercase tracking-wide text-slate-500">Medical History</p>
                <p className="mt-2 text-slate-900 text-sm">{selectedCitizen.healthProfile?.medicalHistory || 'None'}</p>
              </div>
            </div>

            <div className="flex gap-4">
              <Button onClick={() => setSelectedCitizen(null)} className="bg-slate-200 text-slate-900 hover:bg-slate-300">
                Close
              </Button>
            </div>
          </div>
        </Card>
      )}
    </div>
  );
}
