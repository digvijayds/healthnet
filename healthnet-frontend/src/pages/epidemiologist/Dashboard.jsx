import React from 'react';
import { Activity, Users, MapPin, AlertTriangle, TrendingUp, TrendingDown } from 'lucide-react';
import { Stat } from '../../components/ui/Stat';
import { Card, CardHeader, CardTitle, CardContent } from '../../components/ui/Card';
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from '../../components/ui/Table';
import { Badge } from '../../components/ui/Badge';
import { LineChart, Line, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer } from 'recharts';

const MOCK_DATA = [
  { name: 'Jan', cases: 400 },
  { name: 'Feb', cases: 300 },
  { name: 'Mar', cases: 550 },
  { name: 'Apr', cases: 200 },
  { name: 'May', cases: 700 },
  { name: 'Jun', cases: 450 },
];

const MOCK_OUTBREAKS = [
  { id: 1, disease: 'Avian Influenza', location: 'Northern Region', cases: 142, status: 'ACTIVE', date: '2026-05-10' },
  { id: 2, disease: 'Cholera', location: 'Eastern District', cases: 58, status: 'CONTAINED', date: '2026-04-22' },
  { id: 3, disease: 'Dengue Fever', location: 'Metropolitan Area', cases: 310, status: 'ACTIVE', date: '2026-05-01' },
];

export default function Dashboard() {
  return (
    <div className="space-y-6">
      <div>
        <h1 className="text-2xl font-bold tracking-tight text-surface-900">Epidemiologist Console</h1>
        <p className="text-surface-500">National disease surveillance and outbreak monitoring.</p>
      </div>

      <div className="grid gap-6 sm:grid-cols-2 lg:grid-cols-4">
        <Stat 
          title="Active Outbreaks" 
          value="12" 
          icon={AlertTriangle} 
          trend="up" 
          trendValue="2" 
        />
        <Stat 
          title="New Cases (7d)" 
          value="1,432" 
          icon={Users} 
          trend="down" 
          trendValue="15%" 
        />
        <Stat 
          title="Containment Rate" 
          value="84%" 
          icon={Activity} 
          trend="up" 
          trendValue="5%" 
        />
        <Stat 
          title="High Risk Zones" 
          value="4" 
          icon={MapPin} 
        />
      </div>

      <div className="grid gap-6 lg:grid-cols-7">
        <Card className="lg:col-span-4">
          <CardHeader>
            <CardTitle>National Case Trend</CardTitle>
          </CardHeader>
          <CardContent>
            <div className="h-[300px] w-full">
              <ResponsiveContainer width="100%" height="100%">
                <LineChart data={MOCK_DATA} margin={{ top: 5, right: 20, bottom: 5, left: 0 }}>
                  <CartesianGrid strokeDasharray="3 3" stroke="#e2e8f0" vertical={false} />
                  <XAxis dataKey="name" stroke="#64748b" fontSize={12} tickLine={false} axisLine={false} />
                  <YAxis stroke="#64748b" fontSize={12} tickLine={false} axisLine={false} tickFormatter={(value) => `${value}`} />
                  <Tooltip 
                    contentStyle={{ borderRadius: '8px', border: 'none', boxShadow: '0 4px 6px -1px rgb(0 0 0 / 0.1)' }}
                  />
                  <Line type="monotone" dataKey="cases" stroke="#0ea5e9" strokeWidth={3} dot={{ r: 4, fill: '#0ea5e9', strokeWidth: 2, stroke: '#fff' }} activeDot={{ r: 6 }} />
                </LineChart>
              </ResponsiveContainer>
            </div>
          </CardContent>
        </Card>

        <Card className="lg:col-span-3">
          <CardHeader>
            <CardTitle>Recent Outbreaks</CardTitle>
          </CardHeader>
          <CardContent>
            <div className="space-y-4">
              {MOCK_OUTBREAKS.map(outbreak => (
                <div key={outbreak.id} className="flex items-center justify-between p-3 rounded-lg border border-surface-100 hover:bg-surface-50 transition-colors">
                  <div className="flex flex-col">
                    <span className="font-semibold text-surface-900">{outbreak.disease}</span>
                    <span className="text-sm text-surface-500 flex items-center gap-1 mt-0.5">
                      <MapPin className="w-3 h-3" /> {outbreak.location}
                    </span>
                  </div>
                  <div className="flex flex-col items-end gap-1.5">
                    <Badge variant={outbreak.status === 'ACTIVE' ? 'danger' : 'success'}>
                      {outbreak.status}
                    </Badge>
                    <span className="text-xs font-medium text-surface-500">{outbreak.cases} cases</span>
                  </div>
                </div>
              ))}
            </div>
          </CardContent>
        </Card>
      </div>
      
      <Card>
        <CardHeader>
          <CardTitle>Surveillance Regions Overview</CardTitle>
        </CardHeader>
        <CardContent>
          <Table>
            <TableHeader>
              <TableRow>
                <TableHead>Region</TableHead>
                <TableHead>Total Cases</TableHead>
                <TableHead>Active Outbreaks</TableHead>
                <TableHead>Risk Level</TableHead>
                <TableHead className="text-right">Trend</TableHead>
              </TableRow>
            </TableHeader>
            <TableBody>
              <TableRow>
                <TableCell className="font-medium">Northern Region</TableCell>
                <TableCell>3,421</TableCell>
                <TableCell>3</TableCell>
                <TableCell><Badge variant="danger">High</Badge></TableCell>
                <TableCell className="text-right text-rose-600 flex justify-end items-center gap-1"><TrendingUp className="w-4 h-4"/> +12%</TableCell>
              </TableRow>
              <TableRow>
                <TableCell className="font-medium">Eastern District</TableCell>
                <TableCell>1,102</TableCell>
                <TableCell>1</TableCell>
                <TableCell><Badge variant="warning">Moderate</Badge></TableCell>
                <TableCell className="text-right text-emerald-600 flex justify-end items-center gap-1"><TrendingDown className="w-4 h-4"/> -5%</TableCell>
              </TableRow>
              <TableRow>
                <TableCell className="font-medium">Southern Coast</TableCell>
                <TableCell>854</TableCell>
                <TableCell>0</TableCell>
                <TableCell><Badge variant="success">Low</Badge></TableCell>
                <TableCell className="text-right text-surface-500 flex justify-end items-center gap-1">-</TableCell>
              </TableRow>
              <TableRow>
                <TableCell className="font-medium">Metropolitan Area</TableCell>
                <TableCell>8,932</TableCell>
                <TableCell>5</TableCell>
                <TableCell><Badge variant="danger">High</Badge></TableCell>
                <TableCell className="text-right text-rose-600 flex justify-end items-center gap-1"><TrendingUp className="w-4 h-4"/> +21%</TableCell>
              </TableRow>
            </TableBody>
          </Table>
        </CardContent>
      </Card>
    </div>
  );
}
