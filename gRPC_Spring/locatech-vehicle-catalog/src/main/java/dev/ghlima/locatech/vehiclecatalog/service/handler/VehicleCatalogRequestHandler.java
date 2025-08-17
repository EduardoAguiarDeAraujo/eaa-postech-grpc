package dev.ghlima.locatech.vehiclecatalog.service.handler;

import dev.ghlima.locatech.catalog.*;
import dev.ghlima.locatech.vehiclecatalog.exception.VehicleNotFoundException;
import dev.ghlima.locatech.vehiclecatalog.repository.VehicleRepository;
import dev.ghlima.locatech.vehiclecatalog.utils.EntityMessageMapper;
import org.springframework.stereotype.Service;

@Service
public class VehicleCatalogRequestHandler {
  private final VehicleRepository vehicleRepository;
  
  public VehicleCatalogRequestHandler(VehicleRepository vehicleRepository) {
    this.vehicleRepository = vehicleRepository;
  }
  
  public GetVehicleByIdResponse getVehicleById(GetVehicleByIdRequest request){
    var vehicle = vehicleRepository.findById(request.getId()).orElseThrow(() -> new VehicleNotFoundException(request.getId()));
    return EntityMessageMapper.toVehicleProtoMessage(vehicle);
  }
  
  public ListAvailableVehiclesResponse getAllAvailableVehicles(){
    var vehicles = vehicleRepository.findByAvailableTrue();
    return EntityMessageMapper.toListAvailableVehiclesResponseMessage(vehicles);
  }
  
  public AddVehicleResponse saveVehicle(AddVehicleRequest request){
    var vehicle = vehicleRepository.save(EntityMessageMapper.toEntity(request));
    return EntityMessageMapper.toAddVehicleResponseMessage(vehicle);
  }
  
  
}
