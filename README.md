# Geozee Optimizer

Do you like to optimize the fun out of online daily games? Do you like geography quizzes?
If so, then look no further!

This simple Java project was made to help me compete with my brother in [Geozee](https://geozee.earth/),
where the goal is to match a set of countries to a list of attributes in order to maximize the total score.
Each country is assigned a score based on how well it fits the attribute that you have matched it with.

The game involves some optimization, where one country may be the best fit for multiple attributes,
but since each country must be used exactly once, you have to select based on trade-offs and which
configuration allows you to assign each country to an attribute that matches "well enough".

**Geozee Optimizer** helps by taking the burden of optimization off of you and leaving you only the job
of guessing the attributes of each country. The program asks you a simple set of 81 questions
(9 attributes/country x 9 countries) and then performs a brute-force optimization across all
permutations to determine which countries should be assigned to each attribute.

# Usage

### 1. Head to [geozee.earth](https://geozee.earth/) to see the daily puzzle
<img width="400" alt="Geozee.earth landing page" src="https://github.com/user-attachments/assets/3de6adaf-9d6f-4132-8999-998851505e5c" />

_Pictured: The landing page on December 13th, 2026_


### 2. Configure the list of countries & attributes in `countries.properties`
The content in the repository matches the puzzle shown in the image above.

You'll have to set:
- Names for each country (these are just for your reference / input, so alias them if you like)
- Names for each attribute (same here, these are used to form print output & question prompts)
- Types for each attribute. Currently two types are supported:
  - Boolean -- The answer is yes (100 pts) or no (0 pts) for each country
  - Ranked -- Rank the countries in order of the given attribute, and they will be linearly assigned points from 0 to 100

Example:
```properties
country.1.name = UK
country.2.name = Ireland
country.3.name = Sao tome and principe
country.4.name = DRC
country.5.name = Hungary
country.6.name = Senegal
country.7.name = Gambia
country.8.name = Naoero
country.9.name = Laos

attribute.1.name = Smallest Area
attribute.1.type = Ranked

attribute.2.name = Lowest CO2 Per Capita
attribute.2.type = Ranked

attribute.3.name = Touches the tropics
attribute.3.type = Boolean

# Remaining attributes continued below...
```

### 3. Run `Main.java`
You'll be prompted to enter your estimates for the attributes of each country as you have configured in `countries.properties`.

The way that prompts are assigned are different for each type of attribute.

<img width="400" alt="CLI prompts while using the app" src="https://github.com/user-attachments/assets/b926c211-f933-42dd-94f0-a811ab8ad796" />

When you have provided info for all 81 prompts, the optimized output will be presented to you.
Note that the score may differ slightly from the max possible score on Geozee, this is because
the attribute scoring does not exactly match the algorithm on Geozee. In most cases, with accurate
values provided by the user, the optimized result will still be the best on Geozee.

```
Best score is: 887.5
Best permutation is: [Naoero, DRC, Senegal, Laos, Gambia, Hungary, Ireland, UK, Sao tome and principe]
+100 for Naoero in attribute Smallest Area
+100 for DRC in attribute Lowest CO2 Per Capita
+100 for Senegal in attribute Touches the tropics
+100 for Laos in attribute Landlocked
+100 for Gambia in attribute Flag has horizontal stripes
+88 for Hungary in attribute Number of Olympic medals
+100 for Ireland in attribute Human Development Index
+100 for UK in attribute Monarchy
+100 for Sao tome and principe in attribute Island nation

Process finished with exit code 0
```

### 4. Submit the result!

Enjoy the freedom of not having to think about how to optimize your points.
If you didn't get the max score, don't blame me! You probably entered the values in wrong...

<img width="400" alt="Perfect score on geozee using the optimized output" src="https://github.com/user-attachments/assets/81de9d17-da99-4425-892a-ab6813844c06" />

