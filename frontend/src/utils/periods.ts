export interface Period {
  label: string;
  startDate: string;
  endDate: string;
}

const pad = (n: number) => String(n).padStart(2, "0");
const iso = (date: Date, day: number) =>
  `${date.getFullYear()}-${pad(date.getMonth() + 1)}-${pad(day)}`;
const label = (date: Date, day: number) =>
  `${pad(day)}/${pad(date.getMonth() + 1)}/${date.getFullYear()}`;

export function monthFromDate(date: Date): Date {
  return new Date(date.getFullYear(), date.getMonth(), 1);
}

export function shiftMonth(month: Date, offset: number): Date {
  return new Date(month.getFullYear(), month.getMonth() + offset, 1);
}

export function monthFromIso(value: string): Date {
  const [year, month] = value.split("-").map(Number);
  return new Date(year, month - 1, 1);
}

export function periodsForMonth(month: Date): Period[] {
  const previous = shiftMonth(month, -1);
  return [
    { label: `${label(previous, 26)} → ${label(month, 10)}`, startDate: iso(previous, 26), endDate: iso(month, 10) },
    { label: `${label(month, 11)} → ${label(month, 25)}`, startDate: iso(month, 11), endDate: iso(month, 25) },
  ];
}

export function reportingMonth(date: Date): Date {
  const month = monthFromDate(date);
  return date.getDate() >= 26 ? shiftMonth(month, 1) : month;
}
