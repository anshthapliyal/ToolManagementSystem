# Requirements

The original problem statement for the project, tidied up. Where the implementation differs from the
statement, the difference is noted.

## Goal

A hierarchical system for managing tools across an organisation:

- an organisation has many **facilities** (locations);
- a facility has many **workplaces**;
- a workplace has one **tool crib** (its tool store) and many **workstations**;
- each **worker** is assigned to exactly one workstation.

The system streamlines tool usage, request approvals and user responsibilities at every level.

## Roles and responsibilities

### Owner
- Adds and manages facilities, and assigns a facility manager to each.
- Manages the tool catalogue (with images).
- Gets reports: per-location and per-workplace reports, all workplace managers, facility managers, the
  most-demanded, most-broken and highest-priced tools, and the employee list.

### Facility Manager
- Adds and manages workplaces in their facility, and assigns a workplace manager to each.
- Reviews tool cribs, inventory and tool logs across the facility, and adds stock.

### Workplace Manager
- Adds workers and their workstations.
- Adds and assigns tool crib managers for the workplace (a crib can have several).
- Approves or rejects requests for **special** tools.
- Sees the crib inventory, workers, workstations and each worker's tool history.

### Tool Crib Manager
- Approves or rejects requests for **normal** tools.
- Records tool returns (normal and special), including damaged tools.
- Sees the inventory (read-only), outstanding tools and each worker's tool history.

### Worker
- Sees the tools available in their workplace's crib.
- Requests tools and tracks the status of their requests.

Only workers who belong to a workplace can request tools from its crib.

## Tool types

| Property | Meaning |
|---|---|
| **Category: NORMAL** | Approved by the tool crib manager. |
| **Category: SPECIAL** | Approved by the workplace manager. |
| **Perishable** | Consumed on use. Not returned (`UNRETURNABLE`), monitored for loss. |
| **Non-perishable** | Long-term use. Must be returned (`PENDING` until returned), monitored for condition. |

> **Implementation note:** the original statement had special tools approved by both the tool crib manager
> and the workplace manager. The implementation routes special-tool decisions to the workplace manager only.

## Tool handling rules

| Category | Perishable | Decided by | Return date | Return status after approval |
|---|---|---|---|---|
| NORMAL | No | Tool Crib Manager | Set | `PENDING` |
| NORMAL | Yes | Tool Crib Manager | None | `UNRETURNABLE` |
| SPECIAL | No | Workplace Manager | Set | `PENDING` |
| SPECIAL | Yes | Workplace Manager | None | `UNRETURNABLE` |
