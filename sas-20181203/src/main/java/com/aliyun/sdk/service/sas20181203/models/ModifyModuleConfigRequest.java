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
 * {@link ModifyModuleConfigRequest} extends {@link RequestModel}
 *
 * <p>ModifyModuleConfigRequest</p>
 */
public class ModifyModuleConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConfigName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String configName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModuleName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String moduleName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceIp")
    private String sourceIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UuidList")
    private String uuidList;

    private ModifyModuleConfigRequest(Builder builder) {
        super(builder);
        this.configName = builder.configName;
        this.moduleName = builder.moduleName;
        this.sourceIp = builder.sourceIp;
        this.uuidList = builder.uuidList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyModuleConfigRequest create() {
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
     * @return moduleName
     */
    public String getModuleName() {
        return this.moduleName;
    }

    /**
     * @return sourceIp
     */
    public String getSourceIp() {
        return this.sourceIp;
    }

    /**
     * @return uuidList
     */
    public String getUuidList() {
        return this.uuidList;
    }

    public static final class Builder extends Request.Builder<ModifyModuleConfigRequest, Builder> {
        private String configName; 
        private String moduleName; 
        private String sourceIp; 
        private String uuidList; 

        private Builder() {
            super();
        } 

        private Builder(ModifyModuleConfigRequest request) {
            super(request);
            this.configName = request.configName;
            this.moduleName = request.moduleName;
            this.sourceIp = request.sourceIp;
            this.uuidList = request.uuidList;
        } 

        /**
         * <p>The name of the configuration item. This is a legacy Server Guard parameter. The current implementation does not differentiate configuration items by this parameter.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>timescan</p>
         */
        public Builder configName(String configName) {
            this.putQueryParameter("ConfigName", configName);
            this.configName = configName;
            return this;
        }

        /**
         * <p>The name of the module. This is a legacy Server Guard parameter. The current implementation does not differentiate modules by this parameter.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>alihids</p>
         */
        public Builder moduleName(String moduleName) {
            this.putQueryParameter("ModuleName", moduleName);
            this.moduleName = moduleName;
            return this;
        }

        /**
         * <p>The source IP address of the request. You do not need to specify this parameter. The system automatically obtains the value.</p>
         * 
         * <strong>example:</strong>
         * <p>1.2.XXX.XXX</p>
         */
        public Builder sourceIp(String sourceIp) {
            this.putQueryParameter("SourceIp", sourceIp);
            this.sourceIp = sourceIp;
            return this;
        }

        /**
         * <p>The list of server UUIDs for which you want to enable the configuration. The value is a string in JSON array format. The scheduled webshell scan feature is enabled for the assets in the list and disabled for all other assets within the account. If the format is invalid, the list_102 (Invalid server list) error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;a47e3713-ed22-4015-93a3-d88ebe6****&quot;]</p>
         */
        public Builder uuidList(String uuidList) {
            this.putQueryParameter("UuidList", uuidList);
            this.uuidList = uuidList;
            return this;
        }

        @Override
        public ModifyModuleConfigRequest build() {
            return new ModifyModuleConfigRequest(this);
        } 

    } 

}
