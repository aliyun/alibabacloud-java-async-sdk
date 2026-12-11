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
 * {@link CreateSatelliteRequest} extends {@link RequestModel}
 *
 * <p>CreateSatelliteRequest</p>
 */
public class CreateSatelliteRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("satelliteName")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String satelliteName;

    private CreateSatelliteRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.description = builder.description;
        this.satelliteName = builder.satelliteName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSatelliteRequest create() {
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

    public static final class Builder extends Request.Builder<CreateSatelliteRequest, Builder> {
        private String name; 
        private String description; 
        private String satelliteName; 

        private Builder() {
            super();
        } 

        private Builder(CreateSatelliteRequest request) {
            super(request);
            this.name = request.name;
            this.description = request.description;
            this.satelliteName = request.satelliteName;
        } 

        /**
         * <p>The name of the digital worker. It must start with a lowercase letter or a digit, and can contain only lowercase letters, digits, underscores (_), and hyphens (-). It cannot exceed 64 characters in length.</p>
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
         * <p>The description of the environment agent. It cannot exceed 1,024 bytes in length and does not support 4-byte characters such as emojis. Default value: an empty string.</p>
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
         * <p>The name of the environment agent. It cannot be empty or contain only whitespace characters. It cannot exceed 256 bytes in length and does not support 4-byte characters such as emojis.</p>
         * <p>This parameter is required.</p>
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
        public CreateSatelliteRequest build() {
            return new CreateSatelliteRequest(this);
        } 

    } 

}
