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
 * {@link DescribeSasLeftConditionRequest} extends {@link RequestModel}
 *
 * <p>DescribeSasLeftConditionRequest</p>
 */
public class DescribeSasLeftConditionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConditionType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String conditionType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FilterConditions")
    private String filterConditions;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceIp")
    private String sourceIp;

    private DescribeSasLeftConditionRequest(Builder builder) {
        super(builder);
        this.conditionType = builder.conditionType;
        this.filterConditions = builder.filterConditions;
        this.lang = builder.lang;
        this.sourceIp = builder.sourceIp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSasLeftConditionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return conditionType
     */
    public String getConditionType() {
        return this.conditionType;
    }

    /**
     * @return filterConditions
     */
    public String getFilterConditions() {
        return this.filterConditions;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return sourceIp
     */
    public String getSourceIp() {
        return this.sourceIp;
    }

    public static final class Builder extends Request.Builder<DescribeSasLeftConditionRequest, Builder> {
        private String conditionType; 
        private String filterConditions; 
        private String lang; 
        private String sourceIp; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSasLeftConditionRequest request) {
            super(request);
            this.conditionType = request.conditionType;
            this.filterConditions = request.filterConditions;
            this.lang = request.lang;
            this.sourceIp = request.sourceIp;
        } 

        /**
         * <p>The filter condition type. Valid values:</p>
         * <ul>
         * <li><strong>region</strong>: Region.</li>
         * <li><strong>assetType</strong>: Asset type.</li>
         * <li><strong>tag</strong>: Asset tag.</li>
         * <li><strong>clientStatus</strong>: Agent status.</li>
         * <li><strong>os</strong>: Operating system.</li>
         * <li><strong>safeStatus</strong>: Security risk status (baseline check, vulnerability, and security alert).</li>
         * <li><strong>groupId</strong>: Asset group.</li>
         * <li><strong>status</strong>: ECS instance running status.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>region</p>
         */
        public Builder conditionType(String conditionType) {
            this.putQueryParameter("ConditionType", conditionType);
            this.conditionType = conditionType;
            return this;
        }

        /**
         * <p>The additional filter conditions. The value is a JSON-formatted string. Supported keys:</p>
         * <ul>
         * <li><strong>assetType</strong>: The asset type code.</li>
         * <li><strong>tag</strong>: The asset tag ID.</li>
         * <li><strong>safeStatus</strong>: The security risk type. Valid values: healthCheck (baseline check), vul (vulnerability), and suspicious (security alert).</li>
         * <li><strong>region</strong>: The region ID.</li>
         * <li><strong>clientStatus</strong>: The agent status.</li>
         * <li><strong>groupId</strong>: The asset group ID.</li>
         * <li><strong>os</strong>: The operating system.</li>
         * <li><strong>remark</strong>: The asset remark.</li>
         * <li><strong>status</strong>: The ECS instance status.</li>
         * <li><strong>importentAssetName</strong>: The asset importance.
         * The assetType, tag, region, clientStatus, groupId, and os parameters support multiple values, which are separated by commas (,).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        public Builder filterConditions(String filterConditions) {
            this.putQueryParameter("FilterConditions", filterConditions);
            this.filterConditions = filterConditions;
            return this;
        }

        /**
         * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese</li>
         * <li><strong>en</strong>: English</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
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

        @Override
        public DescribeSasLeftConditionRequest build() {
            return new DescribeSasLeftConditionRequest(this);
        } 

    } 

}
