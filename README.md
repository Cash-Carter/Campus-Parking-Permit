## About

This project uses [Maven](https://maven.apache.org/).

## Design

### User Input

User input is handled in `Main`. Most of the user's input is checked with simple regexes to filter out invalid input. The only exeption is when asking for the number of months, where instead the input is passed to the constructor of `MonthsModifier` which will throw an `Exception` if the input is not valid.

### `public interface RateModifier`

The interface `RateModifier` specifies one method `public BigDecimal applyTo(Bigdecimal in)`, which all classes implementing it use to apply thier respective changes to the price.

These classes implement `RateModifier`:
- `CommuterPermitDiscout`
- `SuvVehicleModifier`
- `MotorcycleVehicleModifier`
- `CarpoolDiscount`
- `MonthsModifier`
- `CampusFee`

### `public abstract class Permit`

The abstract class `Permit` has the fields `price` and `rateModifiers`. `rateModifiers` is a `List<RateModifier>` that holds classes implementing the `RateModifier` interface. The `getPrice()` method returns a `RateModifierTrace` which is just basically a linked list holding `effector`, which is what changed the price, and `price`, which is the price after the effector was appied. `Permit` also contains a very simple method to validate that `rateModifiers` is in the correct order.

The classes `CommuterPermit` and `ResidentPermit` inherit from `Permit` and only exist to set the price, and in `CommuterPermit`'s case add a `CommuterPermitDiscout` to `rateModifiers`.