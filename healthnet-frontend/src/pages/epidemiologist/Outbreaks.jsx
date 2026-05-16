import { useState } from 'react';
import Card from '../../components/ui/Card.jsx';
import Input from '../../components/ui/Input.jsx';
import Button from '../../components/ui/Button.jsx';
import useFetch from '../../hooks/useFetch.js';
import { OutbreakAPI } from '../../api/endpoints.js';
import Loading from '../../components/common/Loading.jsx';

export default function Outbreaks(){
  const [tick,setTick]=useState(0);
  const { data, loading } = useFetch(()=>OutbreakAPI.list(0),[tick]);
  const [f,setF]=useState({ disease:'', location:'', startDate:'', status:'ACTIVE', metricsJson:'{}' });
  const u=(k)=>(e)=>setF({...f,[k]:e.target.value});
  const submit=async(e)=>{ e.preventDefault(); await OutbreakAPI.create(f); setTick(t=>t+1); };
  if (loading) return <Loading/>;
  return (
    <div className="space-y-6">
      <Card title="Register outbreak">
        <form onSubmit={submit} className="grid grid-cols-3 gap-4">
          <Input label="Disease" value={f.disease} onChange={u('disease')}/>
          <Input label="Location" value={f.location} onChange={u('location')}/>
          <Input label="Start date" type="date" value={f.startDate} onChange={u('startDate')}/>
          <Input label="Metrics JSON" value={f.metricsJson} onChange={u('metricsJson')}/>
          <div className="col-span-3"><Button type="submit">Register</Button></div>
        </form>
      </Card>
      <Card title="Outbreaks">
        <table className="w-full text-sm">
          <thead><tr className="text-left text-slate-500"><th>Disease</th><th>Location</th><th>Status</th><th>Start</th></tr></thead>
          <tbody>{(data?.content||[]).map(o=>
            <tr key={o.id} className="border-t"><td>{o.disease}</td><td>{o.location}</td><td>{o.status}</td><td>{o.startDate}</td></tr>)}
          </tbody>
        </table>
      </Card>
    </div>
  );
}
