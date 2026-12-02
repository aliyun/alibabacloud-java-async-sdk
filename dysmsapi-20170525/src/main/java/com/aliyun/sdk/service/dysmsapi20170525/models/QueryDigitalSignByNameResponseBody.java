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
 * {@link QueryDigitalSignByNameResponseBody} extends {@link TeaModel}
 *
 * <p>QueryDigitalSignByNameResponseBody</p>
 */
public class QueryDigitalSignByNameResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.Map<String, ?> data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private QueryDigitalSignByNameResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryDigitalSignByNameResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessDeniedDetail
     */
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public java.util.Map<String, ?> getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String accessDeniedDetail; 
        private String code; 
        private java.util.Map<String, ?> data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(QueryDigitalSignByNameResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The details of the access denial. This field is returned only when RAM authentication fails.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The request status code. A value of OK indicates success, and other values indicate error codes.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <ul>
         * <li>gmtModified: The last modification time.</li>
         * <li>creator: The ID of the creator.</li>
         * <li>signName: The name of the SMS signature.</li>
         * <li>qualificationId: The qualification ID, which is the ID of the qualification created by using the API operation or the console.</li>
         * <li>signIndustry: The industry type. Valid values: 0: General (GENERAL). 1: E-commerce and retail (ECOMMERCE).</li>
         * <li>signVersion: The signature version. The number is updated upon version iteration. The current value is 1.</li>
         * <li>telecomRegisterStatus: The registration status with China Telecom. Valid values: 0: Registration failed. 3: Registration succeeded. -1: Registering. -2: Not registered.</li>
         * <li>signCode: The code of the SMS signature.</li>
         * <li>gmtCreate: The creation time.</li>
         * <li>signId: The signature ID, which is the unique identifier of the signature in the system.</li>
         * <li>mobileRegisterStatus: The registration status with China Mobile.</li>
         * <li>SignSource: The source of the signature. Valid values: 0: The full name or abbreviation of an enterprise or institution. 2: The full name or abbreviation of an app. 5: The full name or abbreviation of a trademark. 7: E-commerce or flagship store (this type can only be created by using the API operation).</li>
         * <li>mobileAvailableStatus: The availability on China Mobile. Valid values: 0: Unavailable. 1: Available. When creating a template or sending a digital SMS message, select an available signature whenever possible.</li>
         * <li>unicomRegisterStatus: The registration status with China Unicom. Valid values: 0: Registration failed. 3: Registration succeeded. -1: Registering. -2: Not registered.</li>
         * <li>unicomAvailableStatus: The availability on China Unicom. Valid values: 0: Unavailable. 1: Available. When creating a template or sending a digital SMS message, select an available signature whenever possible.</li>
         * <li>telecomAvailableStatus: The availability on China Telecom. Valid values: 0: Unavailable. 1: Available. When creating a template or sending a digital SMS message, select an available signature whenever possible.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;gmtModified&quot;:1770005896000,&quot;creator&quot;:&quot;UID:1498275912899720&quot;,&quot;signName&quot;:&quot;Rejection reason&quot;,&quot;qualificationId&quot;:2757722,&quot;qualificationVersion&quot;:1768974751432,&quot;signIndustry&quot;:0,&quot;registerStatueReason&quot;:{},&quot;signVersion&quot;:1,&quot;remark&quot;:&quot;&quot;,&quot;telecomRegisterStatus&quot;:-1,&quot;signCode&quot;:&quot;DIGSIGN_100000168688001_1769050485148_pYZu1&quot;,&quot;gmtCreate&quot;:1769050485000,&quot;signId&quot;:22784769,&quot;mobileRegisterStatus&quot;:-1,&quot;signSource&quot;:0,&quot;mobileAvailableStatus&quot;:0,&quot;attachmentList&quot;:[],&quot;unicomRegisterStatus&quot;:3,&quot;unicomAvailableStatus&quot;:1,&quot;signType&quot;:1,&quot;telecomAvailableStatus&quot;:0,&quot;extendMessage&quot;:&quot;{}&quot;}</p>
         */
        public Builder data(java.util.Map<String, ?> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The description of the status code.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>F655A8D5-B967-440B-8683-DAD6FF8DE990</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values: true: Successful. false: Failed.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public QueryDigitalSignByNameResponseBody build() {
            return new QueryDigitalSignByNameResponseBody(this);
        } 

    } 

}
