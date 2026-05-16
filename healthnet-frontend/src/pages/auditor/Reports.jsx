import Stat from '../../components/ui/Stat.jsx';
import Card from '../../components/ui/Card.jsx';
import useFetch from '../../hooks/useFetch.js';
import { ReportAPI } from '../../api/endpoints.js';
import Loading from '../../components/common/Loading.jsx';
import { PieChart, Pie, Cell, Tooltip, ResponsiveContainer } from 'recharts';
const COLORS = ['#10b981','#f59e0b','#3b82f6','#ef4444'];
export default function Reports(){
  const { data, loading } = useFetch(()=>ReportAPI.stats(),[]);
  if (loading) return <Loading/>;
  const pie = Object.entries(data?.casesByStatus||{}).map(([k,v])=>({name:k, value:v}));
  return (
    <div className="space-y-6">
      <div className="grid grid-cols-3 gap-4">
        <Stat label="Total cases" value={data?.totalCases||0}/>
        <Stat label="Active outbreaks" value={data?.activeOutbreaks||0} accent="rose"/>
        <Stat label="Pending compliance" value={data?.pendingCompliance||0} accent="amber"/>
      </div>
      <Card title="Cases distribution">
        <div className="h-72">
          <ResponsiveContainer><PieChart>
            <Pie data={pie} dataKey="value" nameKey="name" outerRadius={100} label>
              {pie.map((_,i)=><Cell key={i} fill={COLORS[i%COLORS.length]}/>)}
            </Pie><Tooltip/>
          </PieChart></ResponsiveContainer>
        </div>
      </Card>
    </div>
  );
}
