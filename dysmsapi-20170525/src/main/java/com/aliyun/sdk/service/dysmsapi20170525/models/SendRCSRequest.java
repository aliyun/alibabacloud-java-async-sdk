// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20170525.models;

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
 * {@link SendRCSRequest} extends {@link RequestModel}
 *
 * <p>SendRCSRequest</p>
 */
public class SendRCSRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FallbackStrategy")
    private String fallbackStrategy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OutId")
    private String outId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PhoneNumbers")
    @com.aliyun.core.annotation.Validation(required = true)
    private String phoneNumbers;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String signName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String templateCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateParam")
    private String templateParam;

    private SendRCSRequest(Builder builder) {
        super(builder);
        this.fallbackStrategy = builder.fallbackStrategy;
        this.outId = builder.outId;
        this.phoneNumbers = builder.phoneNumbers;
        this.signName = builder.signName;
        this.templateCode = builder.templateCode;
        this.templateParam = builder.templateParam;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SendRCSRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fallbackStrategy
     */
    public String getFallbackStrategy() {
        return this.fallbackStrategy;
    }

    /**
     * @return outId
     */
    public String getOutId() {
        return this.outId;
    }

    /**
     * @return phoneNumbers
     */
    public String getPhoneNumbers() {
        return this.phoneNumbers;
    }

    /**
     * @return signName
     */
    public String getSignName() {
        return this.signName;
    }

    /**
     * @return templateCode
     */
    public String getTemplateCode() {
        return this.templateCode;
    }

    /**
     * @return templateParam
     */
    public String getTemplateParam() {
        return this.templateParam;
    }

    public static final class Builder extends Request.Builder<SendRCSRequest, Builder> {
        private String fallbackStrategy; 
        private String outId; 
        private String phoneNumbers; 
        private String signName; 
        private String templateCode; 
        private String templateParam; 

        private Builder() {
            super();
        } 

        private Builder(SendRCSRequest request) {
            super(request);
            this.fallbackStrategy = request.fallbackStrategy;
            this.outId = request.outId;
            this.phoneNumbers = request.phoneNumbers;
            this.signName = request.signName;
            this.templateCode = request.templateCode;
            this.templateParam = request.templateParam;
        } 

        /**
         * <p>The fallback configuration for 5G messages. Pass a JSON string to specify the time threshold, target template, and template variables for falling back to text messages.</p>
         * <p>If <code>FallbackStrategy</code> is omitted, the message does not fall back to a text message after a 5G message sending failure.</p>
         * <ul>
         * <li><code>fallbackTimeThreshold</code> (Object, optional): The fallback time threshold. If <code>FallbackStrategy</code> is passed but this field is omitted, the default relative time of 120 minutes is used. If this field is passed, both <code>type</code> and <code>value</code> are required.<ul>
         * <li><code>type</code> (String): Set to <code>RELATIVE</code> for relative time, or <code>ABSOLUTE</code> for absolute time.</li>
         * <li><code>value</code>: If <code>type</code> is <code>RELATIVE</code>, pass an integer from 1 to 4320, in minutes. If <code>type</code> is <code>ABSOLUTE</code>, pass a string in the <code>yyyy-MM-dd HH:mm:ss</code> format.</li>
         * </ul>
         * </li>
         * <li><code>fallbackPolicies</code> (Array, required): The fallback policies. The current list length must be 1. List elements contain the following fields:<ul>
         * <li><code>priority</code> (Integer, optional): The fallback priority. Currently fixed to 1. Other values are processed as 1.</li>
         * <li><code>targetSmsType</code> (String, required): The target fallback type. Currently, only <code>SMS</code> (text message) is supported.</li>
         * <li><code>targetTemplateCode</code> (String, required): The code of the text message template used for fallback.</li>
         * <li><code>templateVariables</code> (Object, optional): The key-value pairs of the fallback template variables. The key names must match the variable names in the template. The system passes them through with the original key names.</li>
         * <li><code>extraParams</code> (Object, optional): The extended parameters. For example, provide the signature name through <code>signName</code>.</li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;fallbackTimeThreshold&quot;: {
         *     &quot;type&quot;: &quot;RELATIVE&quot;,
         *     &quot;value&quot;: 120
         *   },
         *   &quot;fallbackPolicies&quot;: [
         *     {
         *       &quot;priority&quot;: 1,
         *       &quot;targetSmsType&quot;: &quot;SMS&quot;,
         *       &quot;targetTemplateCode&quot;: &quot;SMS_123456&quot;,
         *       &quot;templateVariables&quot;: {
         *         &quot;code&quot;: &quot;1234&quot;
         *       }
         *     }
         *   ]
         * }</p>
         */
        public Builder fallbackStrategy(String fallbackStrategy) {
            this.putQueryParameter("FallbackStrategy", fallbackStrategy);
            this.fallbackStrategy = fallbackStrategy;
            return this;
        }

        /**
         * <p>The external transaction extension field, which is carried in the receipt message.</p>
         * 
         * <strong>example:</strong>
         * <p>12391244932857</p>
         */
        public Builder outId(String outId) {
            this.putQueryParameter("OutId", outId);
            this.outId = outId;
            return this;
        }

        /**
         * <p>The 11-digit mobile phone number.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>13500001234</p>
         */
        public Builder phoneNumbers(String phoneNumbers) {
            this.putQueryParameter("PhoneNumbers", phoneNumbers);
            this.phoneNumbers = phoneNumbers;
            return this;
        }

        /**
         * <p>The name of the SMS signature.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud 5G Message</p>
         */
        public Builder signName(String signName) {
            this.putQueryParameter("SignName", signName);
            this.signName = signName;
            return this;
        }

        /**
         * <p>The template code.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>RCS_SMS_10001052</p>
         */
        public Builder templateCode(String templateCode) {
            this.putQueryParameter("TemplateCode", templateCode);
            this.templateCode = templateCode;
            return this;
        }

        /**
         * <p>The template parameters in JSON format, such as {&quot;username&quot;:&quot;Li&quot;,&quot;account&quot;:&quot;1001112&quot;}.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;username&quot;:&quot;Li&quot;,&quot;account&quot;:&quot;1001112&quot;}</p>
         */
        public Builder templateParam(String templateParam) {
            this.putQueryParameter("TemplateParam", templateParam);
            this.templateParam = templateParam;
            return this;
        }

        @Override
        public SendRCSRequest build() {
            return new SendRCSRequest(this);
        } 

    } 

}
