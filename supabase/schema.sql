begin;
create table public.family_settings (
 owner_id uuid primary key references auth.users(id) on delete cascade default auth.uid(),
 daily_minutes integer not null default 0 check (daily_minutes in (0,60,120,180,240,300)),
 bedtime_start time,
 bedtime_end time,
 language text not null default 'de' check (language in ('de','es'))
);
alter table public.family_settings enable row level security;
revoke all on public.family_settings from anon, authenticated;
grant select, insert, update, delete on public.family_settings to authenticated;
create policy own_settings_select on public.family_settings for select to authenticated using ((select auth.uid()) = owner_id);
create policy own_settings_insert on public.family_settings for insert to authenticated with check ((select auth.uid()) = owner_id);
create policy own_settings_update on public.family_settings for update to authenticated using ((select auth.uid()) = owner_id) with check ((select auth.uid()) = owner_id);
create policy own_settings_delete on public.family_settings for delete to authenticated using ((select auth.uid()) = owner_id);
commit;
