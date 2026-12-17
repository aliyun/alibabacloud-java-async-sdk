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
 * {@link ModifyRdGlobalConfigRequest} extends {@link RequestModel}
 *
 * <p>ModifyRdGlobalConfigRequest</p>
 */
public class ModifyRdGlobalConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Code")
    @com.aliyun.core.annotation.Validation(required = true)
    private String code;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Config")
    @com.aliyun.core.annotation.Validation(required = true)
    private String config;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceIp")
    private String sourceIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SubCode")
    private String subCode;

    private ModifyRdGlobalConfigRequest(Builder builder) {
        super(builder);
        this.code = builder.code;
        this.config = builder.config;
        this.sourceIp = builder.sourceIp;
        this.subCode = builder.subCode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyRdGlobalConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return config
     */
    public String getConfig() {
        return this.config;
    }

    /**
     * @return sourceIp
     */
    public String getSourceIp() {
        return this.sourceIp;
    }

    /**
     * @return subCode
     */
    public String getSubCode() {
        return this.subCode;
    }

    public static final class Builder extends Request.Builder<ModifyRdGlobalConfigRequest, Builder> {
        private String code; 
        private String config; 
        private String sourceIp; 
        private String subCode; 

        private Builder() {
            super();
        } 

        private Builder(ModifyRdGlobalConfigRequest request) {
            super(request);
            this.code = request.code;
            this.config = request.config;
            this.sourceIp = request.sourceIp;
            this.subCode = request.subCode;
        } 

        /**
         * <p>The code of the global configuration item. Valid values:</p>
         * <ul>
         * <li><strong>PropertyScheduleConfig</strong>: the scheduled collection configuration for Asset Fingerprints.</li>
         * <li><strong>AssetRefreshConfig</strong>: the custom refresh cycle configuration for assets.</li>
         * <li><strong>SuspiciousOverallConfig</strong>: the proactive defense switch configuration.</li>
         * <li><strong>CommonOverallConfig</strong>: the general global switch configuration.</li>
         * <li><strong>ClientConfSetup</strong>: the client resource configuration.</li>
         * <li><strong>ServiceTrailStatus</strong>: the switch for ActionTrail data delivery (service trail).</li>
         * <li><strong>PostPaidAutoBindConfig</strong>: the automatic version binding for pay-as-you-go servers.
         * This parameter is required. If you leave this parameter empty, an invalid parameter error is returned.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ServiceTrailStatus</p>
         */
        public Builder code(String code) {
            this.putQueryParameter("Code", code);
            this.code = code;
            return this;
        }

        /**
         * <p>The value of the configuration item. The format varies based on the Code parameter. Valid values:</p>
         * <ul>
         * <li><strong>PropertyScheduleConfig</strong> and <strong>AssetRefreshConfig</strong>: a JSON array string.</li>
         * <li><strong>SuspiciousOverallConfig</strong> and <strong>CommonOverallConfig</strong>: a JSON object string that contains Type, Config, and NoTargetAsOn.</li>
         * <li><strong>ClientConfSetup</strong>: a JSON object string that contains StrategyTag, StrategyConfig, and StrategyTagValue.</li>
         * <li><strong>ServiceTrailStatus</strong>: a JSON object string that contains Config. Valid values for Config: on and off.</li>
         * <li><strong>PostPaidAutoBindConfig</strong>: an integer string.
         * This parameter is required. If you leave this parameter empty, an invalid parameter error is returned.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Config&quot;:&quot;on&quot;}</p>
         */
        public Builder config(String config) {
            this.putQueryParameter("Config", config);
            this.config = config;
            return this;
        }

        /**
         * <p>The source IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>39.161.XX.XX</p>
         */
        public Builder sourceIp(String sourceIp) {
            this.putQueryParameter("SourceIp", sourceIp);
            this.sourceIp = sourceIp;
            return this;
        }

        /**
         * <p>The code of the child configuration item. This parameter is optional and is used together with the Code parameter to locate a global configuration record. The valid values are determined by the invoke convention.</p>
         * 
         * <strong>example:</strong>
         * <p>sub-config-demo</p>
         */
        public Builder subCode(String subCode) {
            this.putQueryParameter("SubCode", subCode);
            this.subCode = subCode;
            return this;
        }

        @Override
        public ModifyRdGlobalConfigRequest build() {
            return new ModifyRdGlobalConfigRequest(this);
        } 

    } 

}
