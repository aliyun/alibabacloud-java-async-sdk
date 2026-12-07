// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link RemoveDesktopGroupConfigRequest} extends {@link RequestModel}
 *
 * <p>RemoveDesktopGroupConfigRequest</p>
 */
public class RemoveDesktopGroupConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConfigName")
    private String configName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DesktopGroupId")
    private String desktopGroupId;

    private RemoveDesktopGroupConfigRequest(Builder builder) {
        super(builder);
        this.configName = builder.configName;
        this.desktopGroupId = builder.desktopGroupId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RemoveDesktopGroupConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return configName
     */
    public String getConfigName() {
        return this.configName;
    }

    /**
     * @return desktopGroupId
     */
    public String getDesktopGroupId() {
        return this.desktopGroupId;
    }

    public static final class Builder extends Request.Builder<RemoveDesktopGroupConfigRequest, Builder> {
        private String configName; 
        private String desktopGroupId; 

        private Builder() {
            super();
        } 

        private Builder(RemoveDesktopGroupConfigRequest request) {
            super(request);
            this.configName = request.configName;
            this.desktopGroupId = request.desktopGroupId;
        } 

        /**
         * <p>The name of the cloud desktop group configuration to remove.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-config</p>
         */
        public Builder configName(String configName) {
            this.putQueryParameter("ConfigName", configName);
            this.configName = configName;
            return this;
        }

        /**
         * <p>The ID of the cloud desktop group.</p>
         * 
         * <strong>example:</strong>
         * <p>dg-2i8qxpv6t1a03****</p>
         */
        public Builder desktopGroupId(String desktopGroupId) {
            this.putQueryParameter("DesktopGroupId", desktopGroupId);
            this.desktopGroupId = desktopGroupId;
            return this;
        }

        @Override
        public RemoveDesktopGroupConfigRequest build() {
            return new RemoveDesktopGroupConfigRequest(this);
        } 

    } 

}
