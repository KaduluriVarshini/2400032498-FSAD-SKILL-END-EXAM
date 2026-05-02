package com.klef.fsad.exam.service;

import com.klef.fsad.exam.entity.Shipment;

public interface ShipmentService 
{
    
    public Shipment addShipment(Shipment shipment);

    
    public Shipment updateShipment(Long id, Shipment shipment);
}