// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.imm20200930.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link Car} extends {@link TeaModel}
 *
 * <p>Car</p>
 */
public class Car extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Boundary")
    private Boundary boundary;

    @com.aliyun.core.annotation.NameInMap("CarColor")
    private String carColor;

    @com.aliyun.core.annotation.NameInMap("CarColorConfidence")
    private Double carColorConfidence;

    @com.aliyun.core.annotation.NameInMap("CarType")
    private String carType;

    @com.aliyun.core.annotation.NameInMap("CarTypeConfidence")
    private Double carTypeConfidence;

    @com.aliyun.core.annotation.NameInMap("Confidence")
    private Double confidence;

    @com.aliyun.core.annotation.NameInMap("LicensePlates")
    private java.util.List<LicensePlate> licensePlates;

    private Car(Builder builder) {
        this.boundary = builder.boundary;
        this.carColor = builder.carColor;
        this.carColorConfidence = builder.carColorConfidence;
        this.carType = builder.carType;
        this.carTypeConfidence = builder.carTypeConfidence;
        this.confidence = builder.confidence;
        this.licensePlates = builder.licensePlates;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Car create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return boundary
     */
    public Boundary getBoundary() {
        return this.boundary;
    }

    /**
     * @return carColor
     */
    public String getCarColor() {
        return this.carColor;
    }

    /**
     * @return carColorConfidence
     */
    public Double getCarColorConfidence() {
        return this.carColorConfidence;
    }

    /**
     * @return carType
     */
    public String getCarType() {
        return this.carType;
    }

    /**
     * @return carTypeConfidence
     */
    public Double getCarTypeConfidence() {
        return this.carTypeConfidence;
    }

    /**
     * @return confidence
     */
    public Double getConfidence() {
        return this.confidence;
    }

    /**
     * @return licensePlates
     */
    public java.util.List<LicensePlate> getLicensePlates() {
        return this.licensePlates;
    }

    public static final class Builder {
        private Boundary boundary; 
        private String carColor; 
        private Double carColorConfidence; 
        private String carType; 
        private Double carTypeConfidence; 
        private Double confidence; 
        private java.util.List<LicensePlate> licensePlates; 

        private Builder() {
        } 

        private Builder(Car model) {
            this.boundary = model.boundary;
            this.carColor = model.carColor;
            this.carColorConfidence = model.carColorConfidence;
            this.carType = model.carType;
            this.carTypeConfidence = model.carTypeConfidence;
            this.confidence = model.confidence;
            this.licensePlates = model.licensePlates;
        } 

        /**
         * <p>The bounding box of the vehicle.</p>
         */
        public Builder boundary(Boundary boundary) {
            this.boundary = boundary;
            return this;
        }

        /**
         * <p>The vehicle color. Valid values:</p>
         * <ul>
         * <li><p>white: White.</p>
         * </li>
         * <li><p>grey: Grey.</p>
         * </li>
         * <li><p>yellow: Yellow.</p>
         * </li>
         * <li><p>red: Red.</p>
         * </li>
         * <li><p>green: Green.</p>
         * </li>
         * <li><p>blue: Blue.</p>
         * </li>
         * <li><p>black: Black.</p>
         * </li>
         * <li><p>purple: Purple.</p>
         * </li>
         * <li><p>brown: Brown.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>white</p>
         */
        public Builder carColor(String carColor) {
            this.carColor = carColor;
            return this;
        }

        /**
         * <p>The confidence level of the vehicle color. The value ranges from 0 (lowest confidence level) to 1 (highest confidence level).</p>
         * 
         * <strong>example:</strong>
         * <p>0.604</p>
         */
        public Builder carColorConfidence(Double carColorConfidence) {
            this.carColorConfidence = carColorConfidence;
            return this;
        }

        /**
         * <p>The vehicle type. Valid values:</p>
         * <ul>
         * <li><p>car: Car.</p>
         * </li>
         * <li><p>bus: Bus.</p>
         * </li>
         * <li><p>truck: Truck.</p>
         * </li>
         * <li><p>van: Van.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>van</p>
         */
        public Builder carType(String carType) {
            this.carType = carType;
            return this;
        }

        /**
         * <p>The confidence level of the vehicle type. The value ranges from 0 (lowest confidence level) to 1 (highest confidence level).</p>
         * 
         * <strong>example:</strong>
         * <p>0.516</p>
         */
        public Builder carTypeConfidence(Double carTypeConfidence) {
            this.carTypeConfidence = carTypeConfidence;
            return this;
        }

        /**
         * <p>The confidence level of the vehicle. The value ranges from 0 (lowest confidence level) to 1 (highest confidence level).</p>
         * 
         * <strong>example:</strong>
         * <p>0.999</p>
         */
        public Builder confidence(Double confidence) {
            this.confidence = confidence;
            return this;
        }

        /**
         * <p>The list of license plates.</p>
         */
        public Builder licensePlates(java.util.List<LicensePlate> licensePlates) {
            this.licensePlates = licensePlates;
            return this;
        }

        public Car build() {
            return new Car(this);
        } 

    } 

}
