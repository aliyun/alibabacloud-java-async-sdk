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
 * {@link DeleteSatelliteExtensionRequest} extends {@link RequestModel}
 *
 * <p>DeleteSatelliteExtensionRequest</p>
 */
public class DeleteSatelliteExtensionRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String name;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("satelliteId")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String satelliteId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("extensionName")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String extensionName;

    private DeleteSatelliteExtensionRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.satelliteId = builder.satelliteId;
        this.extensionName = builder.extensionName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteSatelliteExtensionRequest create() {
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
     * @return extensionName
     */
    public String getExtensionName() {
        return this.extensionName;
    }

    public static final class Builder extends Request.Builder<DeleteSatelliteExtensionRequest, Builder> {
        private String name; 
        private String satelliteId; 
        private String extensionName; 

        private Builder() {
            super();
        } 

        private Builder(DeleteSatelliteExtensionRequest request) {
            super(request);
            this.name = request.name;
            this.satelliteId = request.satelliteId;
            this.extensionName = request.extensionName;
        } 

        /**
         * <p>The name of the digital employee. The name must start with a lowercase letter or a digit, and can contain only lowercase letters, digits, underscores (_), and hyphens (-). It can be up to 64 characters in length.</p>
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
         * <p>The ID of the environment agent (Satellite). The ID is in the format of sat- followed by 16 lowercase hexadecimal characters.</p>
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
         * <p>The name of the extension to delete. After the extension is deleted, its configuration and credentials cannot be recovered.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>jira</p>
         */
        public Builder extensionName(String extensionName) {
            this.putPathParameter("extensionName", extensionName);
            this.extensionName = extensionName;
            return this;
        }

        @Override
        public DeleteSatelliteExtensionRequest build() {
            return new DeleteSatelliteExtensionRequest(this);
        } 

    } 

}
