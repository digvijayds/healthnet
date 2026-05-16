import { useState } from 'react';
import Card from '../../components/ui/Card.jsx';
import Input from '../../components/ui/Input.jsx';
import Button from '../../components/ui/Button.jsx';
import useFetch from '../../hooks/useFetch.js';
import { VaccinationAPI } from '../../api/endpoints.js';
import Loading from '../../components/common/Loading.jsx';

export default function Programs(){
  const [tick,setTick]=useState(0);
  const { data, loading } = useFetch(()=>VaccinationAPI.programs(),[tick]);
  const [f,setF]=useState({ name:'', vaccine:'', startDate:'', status:'ACTIVE' });
  const u=(k)=>(e)=>setF({...f,[k]:e.target.value});
  const submit=async(e)=>{ e.preventDefault(); await VaccinationAPI.createProgram(f); setTick(t=>t+1); };
  if (loading) return <Loading/>;
  return (
    <div className="space-y-6">
      <Card title="New program">
        <form onSubmit={submit} className="grid grid-cols-4 gap-4">
          <Input label="Name" value={f.name} onChange={u('name')}/>
          <Input label="Vaccine" value={f.vaccine} onChange={u('vaccine')}/>
          <Input label="Start date" type="date" value={f.startDate} onChange={u('startDate')}/>
          <div className="flex items-end"><Button type="submit">Create</Button></div>
        </form>
      </Card>
      <Card title="Programs">
        <table className="w-full text-sm">
          <thead><tr className="text-left text-slate-500"><th>Name</th><th>Vaccine</th><th>Status</th></tr></thead>
          <tbody>{(data?.content||[]).map(p=>
            <tr key={p.id} className="border-t"><td>{p.name}</td><td>{p.vaccine}</td><td>{p.status}</td></tr>)}
          </tbody>
        </table>
      </Card>
    </div>
  );
}
