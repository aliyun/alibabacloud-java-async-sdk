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
 * {@link UpdateSatelliteRequest} extends {@link RequestModel}
 *
 * <p>UpdateSatelliteRequest</p>
 */
public class UpdateSatelliteRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String name;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("satelliteId")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String satelliteId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("satelliteName")
    private String satelliteName;

    private UpdateSatelliteRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.satelliteId = builder.satelliteId;
        this.description = builder.description;
        this.satelliteName = builder.satelliteName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSatelliteRequest create() {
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
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return satelliteName
     */
    public String getSatelliteName() {
        return this.satelliteName;
    }

    public static final class Builder extends Request.Builder<UpdateSatelliteRequest, Builder> {
        private String name; 
        private String satelliteId; 
        private String description; 
        private String satelliteName; 

        private Builder() {
            super();
        } 

        private Builder(UpdateSatelliteRequest request) {
            super(request);
            this.name = request.name;
            this.satelliteId = request.satelliteId;
            this.description = request.description;
            this.satelliteName = request.satelliteName;
        } 

        /**
         * <p>The name of the digital worker. It must start with a lowercase letter or a digit, and can contain only lowercase letters, digits, underscores (_), and hyphens (-). The name cannot exceed 64 characters in length.</p>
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
         * <p>The ID of the environment agent (Satellite). The format is sat- followed by 16 lowercase hexadecimal characters.</p>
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
         * <p>The new description. If this field is not specified, the original value is retained. If an empty string is specified, the description is cleared. The description cannot exceed 1,024 bytes in length and must not contain 4-byte characters such as emojis.</p>
         * 
         * <strong>example:</strong>
         * <p>Environment agent in the production network</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The new name of the environment agent. If this field is not specified, the original value is retained. If this field is specified, it cannot be empty or contain only whitespace characters, cannot exceed 256 bytes in length, and must not contain 4-byte characters such as emojis.</p>
         * 
         * <strong>example:</strong>
         * <p>prod-network</p>
         */
        public Builder satelliteName(String satelliteName) {
            this.putBodyParameter("satelliteName", satelliteName);
            this.satelliteName = satelliteName;
            return this;
        }

        @Override
        public UpdateSatelliteRequest build() {
            return new UpdateSatelliteRequest(this);
        } 

    } 

}
