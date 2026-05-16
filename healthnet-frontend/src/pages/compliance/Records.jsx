import { useState } from 'react';
import Card from '../../components/ui/Card.jsx';
import Input from '../../components/ui/Input.jsx';
import Button from '../../components/ui/Button.jsx';
import useFetch from '../../hooks/useFetch.js';
import { ComplianceAPI } from '../../api/endpoints.js';
import Loading from '../../components/common/Loading.jsx';
export default function Records(){
  const [tick,setTick]=useState(0);
  const { data, loading } = useFetch(()=>ComplianceAPI.list(),[tick]);
  const [f,setF]=useState({ type:'CASE', referenceId:1, findings:'', status:'PENDING' });
  const u=(k)=>(e)=>setF({...f,[k]:e.target.value});
  const submit=async(e)=>{ e.preventDefault();
    await ComplianceAPI.create({...f, referenceId:Number(f.referenceId)}); setTick(t=>t+1);
  };
  if (loading) return <Loading/>;
  return (
    <div className="space-y-6">
      <Card title="New compliance record">
        <form onSubmit={submit} className="grid grid-cols-4 gap-4">
          <label><span className="text-sm text-slate-600">Type</span>
            <select value={f.type} onChange={u('type')} className="mt-1 w-full border rounded px-3 py-2">
              {['CASE','OUTBREAK','VACCINATION'].map(t=><option key={t}>{t}</option>)}
            </select></label>
          <Input label="Reference ID" value={f.referenceId} onChange={u('referenceId')}/>
          <Input label="Findings" value={f.findings} onChange={u('findings')}/>
          <div className="flex items-end"><Button type="submit">Save</Button></div>
        </form>
      </Card>
      <Card title="Records">
        <table className="w-full text-sm">
          <thead><tr className="text-left text-slate-500"><th>Type</th><th>Ref</th><th>Status</th><th>Findings</th></tr></thead>
          <tbody>{(data?.content||data||[]).map(r=>
            <tr key={r.id} className="border-t"><td>{r.type}</td><td>{r.referenceId}</td><td>{r.status}</td><td>{r.findings}</td></tr>)}
          </tbody>
        </table>
      </Card>
    </div>
  );
}
