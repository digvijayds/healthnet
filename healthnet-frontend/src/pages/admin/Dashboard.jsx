import React from 'react';
import { Users, Syringe, Activity, ShieldCheck, UserCheck, Stethoscope } from 'lucide-react';
import { Stat } from '../../components/ui/Stat';
import { Card, CardHeader, CardTitle, CardContent } from '../../components/ui/Card';
import { Badge } from '../../components/ui/Badge';
import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer } from 'recharts';

const MOCK_DATA = [
  { name: 'Northern', value: 85 },
  { name: 'Eastern', value: 65 },
  { name: 'Southern', value: 92 },
  { name: 'Western', value: 78 },
  { name: 'Central', value: 88 },
];

export default function Dashboard() {
  return (
    <div className="space-y-6">
      <div>
        <h1 className="text-2xl font-bold tracking-tight text-surface-900">Health Administrator Panel</h1>
        <p className="text-surface-500">System overview, user management, and national program tracking.</p>
      </div>

      <div className="grid gap-6 sm:grid-cols-2 lg:grid-cols-4">
        <Stat 
          title="Total Registered Citizens" 
          value="1,245,892" 
          icon={Users} 
          trend="up" 
          trendValue="1.2%" 
        />
        <Stat 
          title="Verified Profiles" 
          value="89.4%" 
          icon={UserCheck} 
          trend="up" 
          trendValue="0.5%" 
        />
        <Stat 
          title="Active Doctors" 
          value="4,521" 
          icon={Stethoscope} 
        />
        <Stat 
          title="System Compliance" 
          value="98.2%" 
          icon={ShieldCheck} 
          trend="up" 
          trendValue="0.1%" 
        />
      </div>

      <div className="grid gap-6 lg:grid-cols-2">
        <Card>
          <CardHeader>
            <CardTitle className="flex items-center gap-2">
              <Syringe className="w-5 h-5 text-brand-600" />
              National Vaccination Coverage (%)
            </CardTitle>
          </CardHeader>
          <CardContent>
            <div className="h-[300px] w-full">
              <ResponsiveContainer width="100%" height="100%">
                <BarChart data={MOCK_DATA} margin={{ top: 20, right: 0, bottom: 0, left: 0 }}>
                  <CartesianGrid strokeDasharray="3 3" vertical={false} stroke="#e2e8f0" />
                  <XAxis dataKey="name" stroke="#64748b" fontSize={12} tickLine={false} axisLine={false} />
                  <YAxis stroke="#64748b" fontSize={12} tickLine={false} axisLine={false} />
                  <Tooltip cursor={{fill: '#f1f5f9'}} contentStyle={{ borderRadius: '8px', border: 'none', boxShadow: '0 4px 6px -1px rgb(0 0 0 / 0.1)' }}/>
                  <Bar dataKey="value" fill="#0ea5e9" radius={[4, 4, 0, 0]} maxBarSize={50} />
                </BarChart>
              </ResponsiveContainer>
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader>
            <CardTitle className="flex items-center gap-2">
              <Activity className="w-5 h-5 text-rose-600" />
              Active System Alerts
            </CardTitle>
          </CardHeader>
          <CardContent>
            <div className="space-y-4">
              <div className="p-4 bg-rose-50 border border-rose-100 rounded-lg">
                <div className="flex justify-between items-start mb-2">
                  <h4 className="font-semibold text-rose-800">High Server Load Detected</h4>
                  <Badge variant="danger">Critical</Badge>
                </div>
                <p className="text-sm text-rose-600">Database connection pool reaching 90% capacity in Eastern region due to vaccination drive registration spike.</p>
              </div>
              <div className="p-4 bg-amber-50 border border-amber-100 rounded-lg">
                <div className="flex justify-between items-start mb-2">
                  <h4 className="font-semibold text-amber-800">Compliance Audit Pending</h4>
                  <Badge variant="warning">Warning</Badge>
                </div>
                <p className="text-sm text-amber-700">3 hospitals in Metropolitan Area have not submitted their weekly case reconciliation reports.</p>
              </div>
              <div className="p-4 bg-brand-50 border border-brand-100 rounded-lg">
                <div className="flex justify-between items-start mb-2">
                  <h4 className="font-semibold text-brand-800">New User Batch Ready</h4>
                  <Badge variant="primary">Info</Badge>
                </div>
                <p className="text-sm text-brand-700">42 new Epidemiologist accounts have been requested and are awaiting admin approval.</p>
              </div>
            </div>
          </CardContent>
        </Card>
      </div>
    </div>
  );
}
