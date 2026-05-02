package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

import com.klef.fsad.exam.entity.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;

@Service
public class ShipmentServiceImpl implements ShipmentService
{
    @Autowired
    private ShipmentRepository shipmentRepository;

    
    @Override
    public Shipment addShipment(Shipment shipment) 
    {
        if (shipment.getShipmentId() == null) 
        {
            throw new RuntimeException("Shipment ID must not be null");
        }
        return shipmentRepository.save(shipment);
    }

    
    @Override
    public Shipment updateShipment(Long id, Shipment shipment) 
    {
        Optional<Shipment> optional = shipmentRepository.findById(id);

        if (optional.isPresent()) 
        {
            Shipment existing = optional.get();

            existing.setName(shipment.getName());
            existing.setShipmentDate(shipment.getShipmentDate());
            existing.setStatus(shipment.getStatus());
            existing.setOrigin(shipment.getOrigin());
            existing.setDestination(shipment.getDestination());

            return shipmentRepository.save(existing);
        } 
        else 
        {
            throw new RuntimeException("Shipment not found");
        }
    }
}