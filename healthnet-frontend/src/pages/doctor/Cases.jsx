import Card from '../../components/ui/Card.jsx';
import useFetch from '../../hooks/useFetch.js';
import { CaseAPI } from '../../api/endpoints.js';
import Loading from '../../components/common/Loading.jsx';
export default function Cases(){
  const { data, loading } = useFetch(()=>CaseAPI.list(0),[]);
  if (loading) return <Loading/>;
  return (
    <Card title="Cases">
      <table className="w-full text-sm">
        <thead className="border-b"><tr className="text-left text-slate-500"><th className="py-2">ID</th><th className="py-2">Citizen</th><th className="py-2">Disease</th><th className="py-2">Status</th><th className="py-2">Doctor</th></tr></thead>
        <tbody>{(data?.content||[]).map(c => (
          <tr key={c.id} className="border-t hover:bg-slate-50">
            <td className="py-2">{c.id}</td>
            <td className="py-2">{c.citizenName || c.citizenId}</td>
            <td className="py-2">{c.diseaseType ? `${c.disease} (${c.diseaseType})` : c.disease}</td>
            <td className="py-2">{c.status}</td>
            <td className="py-2">{c.doctorName || 'N/A'}</td>
          </tr>
        ))}
        </tbody>
      </table>
    </Card>
  );
}
