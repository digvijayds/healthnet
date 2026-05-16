import React from 'react';
import { Card, CardContent, CardHeader, CardTitle } from './Card';
import { cn } from './Button';

export function Stat({ title, value, icon: Icon, trend, trendValue, className }) {
  return (
    <Card className={cn("overflow-hidden", className)}>
      <CardHeader className="flex flex-row items-center justify-between pb-2">
        <CardTitle className="text-sm font-medium text-surface-500">
          {title}
        </CardTitle>
        {Icon && <Icon className="h-4 w-4 text-surface-400" />}
      </CardHeader>
      <CardContent>
        <div className="text-2xl font-bold font-display text-surface-900">{value}</div>
        {trend && trendValue && (
          <p className={cn(
            "text-xs mt-1",
            trend === 'up' ? "text-emerald-600" : trend === 'down' ? "text-rose-600" : "text-surface-500"
          )}>
            {trend === 'up' ? '↑' : trend === 'down' ? '↓' : ''} {trendValue} from last month
          </p>
        )}
      </CardContent>
    </Card>
  );
}

export default Stat;
