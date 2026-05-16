import Card from '../../components/ui/Card.jsx';
import useFetch from '../../hooks/useFetch.js';
import { VaccinationAPI } from '../../api/endpoints.js';
import Loading from '../../components/common/Loading.jsx';
export default function Vaccinations(){
  const { data, loading } = useFetch(()=>VaccinationAPI.immunizations(),[]);
  if (loading) return <Loading/>;
  return (
    <Card title="My Vaccinations">
      <table className="w-full text-sm">
        <thead><tr className="text-left text-slate-500"><th>Program</th><th>Date</th><th>Dose</th><th>Batch</th></tr></thead>
        <tbody>{(data?.content||[]).map(i=>
          <tr key={i.id} className="border-t"><td>{i.programId}</td><td>{i.administeredDate}</td><td>{i.doseNumber}</td><td>{i.batchNumber}</td></tr>)}
        </tbody>
      </table>
    </Card>
  );
}
