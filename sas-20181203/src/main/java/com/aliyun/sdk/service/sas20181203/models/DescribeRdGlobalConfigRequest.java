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
 * {@link DescribeRdGlobalConfigRequest} extends {@link RequestModel}
 *
 * <p>DescribeRdGlobalConfigRequest</p>
 */
public class DescribeRdGlobalConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Code")
    @com.aliyun.core.annotation.Validation(required = true)
    private String code;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceIp")
    private String sourceIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SubCode")
    private String subCode;

    private DescribeRdGlobalConfigRequest(Builder builder) {
        super(builder);
        this.code = builder.code;
        this.sourceIp = builder.sourceIp;
        this.subCode = builder.subCode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeRdGlobalConfigRequest create() {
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

    public static final class Builder extends Request.Builder<DescribeRdGlobalConfigRequest, Builder> {
        private String code; 
        private String sourceIp; 
        private String subCode; 

        private Builder() {
            super();
        } 

        private Builder(DescribeRdGlobalConfigRequest request) {
            super(request);
            this.code = request.code;
            this.sourceIp = request.sourceIp;
            this.subCode = request.subCode;
        } 

        /**
         * <p>The code of the global configuration item. Valid values:</p>
         * <ul>
         * <li><strong>PropertyScheduleConfig</strong>: the scheduled collection configuration for Asset Fingerprints.</li>
         * <li><strong>AssetRefreshConfig</strong>: the custom cycle configuration for asset refresh.</li>
         * <li><strong>SuspiciousOverallConfig</strong>: the proactive defense switch configuration.</li>
         * <li><strong>CommonOverallConfig</strong>: the general global switch configuration.</li>
         * <li><strong>ClientConfSetup</strong>: the client resource configuration.</li>
         * <li><strong>ServiceTrailStatus</strong>: the ActionTrail data delivery (service trail) switch.</li>
         * <li><strong>PostPaidAutoBindConfig</strong>: the automatic edition binding configuration for pay-as-you-go servers.
         * This parameter is required. If this parameter is left empty, an invalid parameter error is returned.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CommonOverallConfig</p>
         */
        public Builder code(String code) {
            this.putQueryParameter("Code", code);
            this.code = code;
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
         * <p>The code of the child configuration item. This parameter is optional and is used together with Code to locate a global configuration record. The valid values are determined by the convention when you invoke the API.</p>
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
        public DescribeRdGlobalConfigRequest build() {
            return new DescribeRdGlobalConfigRequest(this);
        } 

    } 

}
