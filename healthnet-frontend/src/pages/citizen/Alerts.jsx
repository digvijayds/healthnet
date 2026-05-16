import Card from '../../components/ui/Card.jsx';
import useFetch from '../../hooks/useFetch.js';
import { NotificationAPI } from '../../api/endpoints.js';
import Loading from '../../components/common/Loading.jsx';
export default function Alerts(){
  const { data, loading } = useFetch(()=>NotificationAPI.mine(),[]);
  if (loading) return <Loading/>;
  return (
    <Card title="Alerts">
      {(data||[]).length===0 && <div className="text-slate-500">No notifications.</div>}
      <ul className="space-y-2">{(data||[]).map(n=>
        <li key={n.id} className="border-l-4 border-emerald-500 bg-emerald-50 p-3 rounded">
          <div className="font-semibold">[{n.category}] {n.title}</div>
          <div className="text-sm">{n.message}</div>
        </li>)}
      </ul>
    </Card>
  );
}
