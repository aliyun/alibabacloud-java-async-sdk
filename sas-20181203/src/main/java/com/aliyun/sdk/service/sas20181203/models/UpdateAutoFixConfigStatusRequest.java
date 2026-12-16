// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link UpdateAutoFixConfigStatusRequest} extends {@link RequestModel}
 *
 * <p>UpdateAutoFixConfigStatusRequest</p>
 */
public class UpdateAutoFixConfigStatusRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConfigId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String configId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Enable")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer enable;

    private UpdateAutoFixConfigStatusRequest(Builder builder) {
        super(builder);
        this.configId = builder.configId;
        this.enable = builder.enable;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAutoFixConfigStatusRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return configId
     */
    public String getConfigId() {
        return this.configId;
    }

    /**
     * @return enable
     */
    public Integer getEnable() {
        return this.enable;
    }

    public static final class Builder extends Request.Builder<UpdateAutoFixConfigStatusRequest, Builder> {
        private String configId; 
        private Integer enable; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAutoFixConfigStatusRequest request) {
            super(request);
            this.configId = request.configId;
            this.enable = request.enable;
        } 

        /**
         * <p>The resource ID (UUID string) of the automatic fix configuration. You can obtain this ID from the return value after a successful call to AddOrUpdateAutoFixConfig. If the configuration does not exist, the configNotExist error is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>b3a1f8e2-6c4d-4e5f-9a8b-1c2d3e4f****</p>
         */
        public Builder configId(String configId) {
            this.putQueryParameter("ConfigId", configId);
            this.configId = configId;
            return this;
        }

        /**
         * <p>Specifies whether to enable the automatic fix configuration. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Disabled.</li>
         * <li><strong>1</strong>: Enabled.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder enable(Integer enable) {
            this.putQueryParameter("Enable", enable);
            this.enable = enable;
            return this;
        }

        @Override
        public UpdateAutoFixConfigStatusRequest build() {
            return new UpdateAutoFixConfigStatusRequest(this);
        } 

    } 

}
