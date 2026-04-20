# wow-commodities

A small Java project I built in high school to work around a weird gap in the old World of Warcraft auction house.

At the time, only commodity items could be traded across realms, but the in-game auction house did not make commodity items obvious and did not let you sort them cleanly. Blizzard's WoW web API exposed a commodities endpoint, so this tool pulled that data, grouped auctions by item ID, and printed the cheapest commodities it could find.

Blizzard later made the auction house cross-realm by default, so this repo is mostly a preserved snapshot of that earlier workaround.

## What it does

- Fetches the WoW commodities auction feed from the Blizzard API
- Groups auctions by item ID
- Calculates total quantity and total price for each commodity
- Looks up item names for the cheapest results
- Prints the 10 cheapest commodities

## Project status

This is an intentionally light cleanup of an older personal project. The goal is to keep the code close to the original version while making the repo easier to understand and safer to share.

## Running it

Requirements:

- Java 18
- Maven
- A Blizzard API client ID and client secret

Set your credentials as environment variables:

```bash
export BLIZZARD_CLIENT_ID=your_client_id
export BLIZZARD_CLIENT_SECRET=your_client_secret
```

Then open the project in your IDE and run `com.commodities.Commodities`.

If you want to test with the included sample payload instead of the live API, the project includes `commodities.json`, and `Commodities.java` already has a commented-out mock-loading line you can switch to.

## Why it existed

The original use case was simple: find cheap cross-realm commodity listings so gold could be moved between realms by buying and re-listing those items with a friend. It was a narrow little utility for a very specific auction-house quirk, and that is exactly why I liked it enough to build it.
