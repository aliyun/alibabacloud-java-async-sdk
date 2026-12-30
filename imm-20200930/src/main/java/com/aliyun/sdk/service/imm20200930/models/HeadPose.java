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
 * {@link HeadPose} extends {@link TeaModel}
 *
 * <p>HeadPose</p>
 */
public class HeadPose extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Pitch")
    private Float pitch;

    @com.aliyun.core.annotation.NameInMap("Roll")
    private Float roll;

    @com.aliyun.core.annotation.NameInMap("Yaw")
    private Float yaw;

    private HeadPose(Builder builder) {
        this.pitch = builder.pitch;
        this.roll = builder.roll;
        this.yaw = builder.yaw;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static HeadPose create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return pitch
     */
    public Float getPitch() {
        return this.pitch;
    }

    /**
     * @return roll
     */
    public Float getRoll() {
        return this.roll;
    }

    /**
     * @return yaw
     */
    public Float getYaw() {
        return this.yaw;
    }

    public static final class Builder {
        private Float pitch; 
        private Float roll; 
        private Float yaw; 

        private Builder() {
        } 

        private Builder(HeadPose model) {
            this.pitch = model.pitch;
            this.roll = model.roll;
            this.yaw = model.yaw;
        } 

        /**
         * <p>The pitch angle of the face. Valid values range from -180 to 180 degrees. The recommended reliable range is -30 to 30 degrees.</p>
         * 
         * <strong>example:</strong>
         * <p>18.385589599609375</p>
         */
        public Builder pitch(Float pitch) {
            this.pitch = pitch;
            return this;
        }

        /**
         * <p>The roll angle. Valid values range from -180 to 180 degrees. The recommended reliable range is -45 to 45 degrees.</p>
         * 
         * <strong>example:</strong>
         * <p>4.204030513763428</p>
         */
        public Builder roll(Float roll) {
            this.roll = roll;
            return this;
        }

        /**
         * <p>The yaw angle of the face. Valid values range from -180 to 180 degrees. The recommended reliable range is -80 to 80 degrees.</p>
         * 
         * <strong>example:</strong>
         * <p>2.4945924282073975</p>
         */
        public Builder yaw(Float yaw) {
            this.yaw = yaw;
            return this;
        }

        public HeadPose build() {
            return new HeadPose(this);
        } 

    } 

}
