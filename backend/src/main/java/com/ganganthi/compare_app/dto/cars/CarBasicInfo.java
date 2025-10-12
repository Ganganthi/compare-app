package com.ganganthi.compare_app.dto.cars;

import com.ganganthi.compare_app.dto.cars.enums.TransmissionType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarBasicInfo {
    // Model
    private String group;
    private String manufacturer;
    private String model;
    private String version;
    private CarCategory carCategory;
    private Integer year;

    // Mechanical
    private TransmissionType transmissionType;
    private Double zeroToHundredKmTimeInSeconds;
    private String drivetrain;
    private Double engineHp;
    private Double engineTorque;
    private String engineType;
    private Double fuelConsumptionKml;
    private Double batterSizeKwh;

    // Dimensions
    private Double lengthCm;
    private Double widthCm;
    private Double heightCm;
    private Double groundClearanceCm;
    private Integer weightKg;

    // Steering
    private Boolean hasElectricSteering;
    private Boolean hasVerticalSteeringWheelAdjustment;
    private Boolean hasDepthSteeringWheelAdjustment;

    // Tires and breaks
    private Integer tireDiameterInch;
    private Boolean hasAlloyWheels;
    private Boolean hasDiscOnAllWheels;
    private Boolean hasSpareTire;
    private Boolean hasElectronicHandBreak;
    private Boolean hasAbsBreak;
    
    // Internals
    private Boolean hasAutoDimmingRearViewMirror;
    private Boolean hasLeatherSeats;
    private Boolean hasSoftTouchDoors;
    private Boolean hasSoftTouchDashboard;


    // Multimedia and connectivity
    private Boolean hasBackSeatUsb;
    private Double screenSizeInch;
    private Boolean hasCarPlay;
    private Boolean hasAndroidAuto;
    private Boolean hasWirelessCharger;
    private Boolean hasWirelessChargerVentilation;

    // AC
    private Boolean hasPhysicalAcButtons;
    private Boolean hasDualZoneAc;
    private Boolean hasElectronicAc;
    private Boolean hasBackSeatAcVents;

    // Safety and ADAS
    private Integer airbagCount;
    private Boolean hasLaneAssist;
    private Boolean hasBlindSpotMonitor;
    private Boolean hasAdaptiveCruiseControl;
    private Boolean hasEmergencyBreak;
    private Boolean hasAutoHighBeam;
    private Boolean hasDaytimeRunningLights;
    private Boolean hasAutoLights;
    private Boolean has360Camera;
    private Boolean hasFrontProximitySensor;
    private Boolean hasRearProximitySensor;
    private Boolean hasRearCamera;

    // Others
    private Integer doors;
    private Integer seats;
    private Boolean hasBackSeatElevatedFloor;
    private Boolean hasProximityKey;

    // Luxury items
    private String[] extras;
    private Boolean hasElectronicSeatAdjustment;
    private Boolean hasHud;
    private Boolean hasSunRoof;
    private Boolean hasElectronicTrunk;
}
