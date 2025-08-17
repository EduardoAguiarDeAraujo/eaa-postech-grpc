package dev.ghlima.locatech.vehiclecatalog.utils;

import dev.ghlima.locatech.catalog.*;
import dev.ghlima.locatech.vehiclecatalog.entity.Vehicle;

import java.util.List;

public class EntityMessageMapper {
  
  public static Vehicle toEntity(AddVehicleRequest vehicle){

    return new Vehicle(
      vehicle.getVehicle().getMake(),
      vehicle.getVehicle().getModel(),
      vehicle.getVehicle().getCategory(),
      vehicle.getVehicle().getIsAvailable()
    );
  }
  
  public static GetVehicleByIdResponse toVehicleProtoMessage(Vehicle vehicle){
    return GetVehicleByIdResponse.newBuilder().setVehicle(
      VehicleProto.newBuilder()
        .setId(vehicle.getId())
        .setMake(vehicle.getMake())
        .setModel(vehicle.getModel())
        .setCategory(vehicle.getCategory())
        .setIsAvailable(vehicle.getAvailable())
        .build()
    ).build();
  }
  
  public static ListAvailableVehiclesResponse toListAvailableVehiclesResponseMessage(List<Vehicle> vehicles){
    var vehiclesProto = vehicles.stream().map(
      vehicle -> VehicleProto.newBuilder()
        .setId(vehicle.getId())
        .setMake(vehicle.getMake())
        .setModel(vehicle.getModel())
        .setCategory(vehicle.getCategory())
        .setIsAvailable(vehicle.getAvailable())
        .build()
    ).toList();
    return ListAvailableVehiclesResponse.newBuilder().addAllVehicles(vehiclesProto).build();
  }
  
  public static AddVehicleResponse toAddVehicleResponseMessage(Vehicle vehicle){
    return AddVehicleResponse.newBuilder()
      .setVehicleId( vehicle.getId())
      .setMessage("Vehicle added successfully")
      .build();
  }
}
