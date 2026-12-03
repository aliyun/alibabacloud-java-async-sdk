// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starops20260428.models;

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
 * {@link UnbindSatelliteMachineRequest} extends {@link RequestModel}
 *
 * <p>UnbindSatelliteMachineRequest</p>
 */
public class UnbindSatelliteMachineRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String name;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("satelliteId")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String satelliteId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("machineId")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String machineId;

    private UnbindSatelliteMachineRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.satelliteId = builder.satelliteId;
        this.machineId = builder.machineId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UnbindSatelliteMachineRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return satelliteId
     */
    public String getSatelliteId() {
        return this.satelliteId;
    }

    /**
     * @return machineId
     */
    public String getMachineId() {
        return this.machineId;
    }

    public static final class Builder extends Request.Builder<UnbindSatelliteMachineRequest, Builder> {
        private String name; 
        private String satelliteId; 
        private String machineId; 

        private Builder() {
            super();
        } 

        private Builder(UnbindSatelliteMachineRequest request) {
            super(request);
            this.name = request.name;
            this.satelliteId = request.satelliteId;
            this.machineId = request.machineId;
        } 

        /**
         * <p>The name of the digital employee. It must start with a lowercase letter or a digit, and can contain only lowercase letters, digits, underscores (_), and hyphens (-). The name can be up to 64 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ops-bot</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The ID of the environment proxy (Satellite). The ID is in the format of sat- followed by 16 lowercase hexadecimal characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sat-0123456789abcdef</p>
         */
        public Builder satelliteId(String satelliteId) {
            this.putPathParameter("satelliteId", satelliteId);
            this.satelliteId = satelliteId;
            return this;
        }

        /**
         * <p>The ID of the machine to be dissociated. The ID is in the format of c- followed by 16 lowercase hexadecimal characters. You can obtain the ID by calling the ListSatelliteMachines operation. After the machine is dissociated, you can use the same binding token to reassociate a machine.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c-0123456789abcdef</p>
         */
        public Builder machineId(String machineId) {
            this.putPathParameter("machineId", machineId);
            this.machineId = machineId;
            return this;
        }

        @Override
        public UnbindSatelliteMachineRequest build() {
            return new UnbindSatelliteMachineRequest(this);
        } 

    } 

}
