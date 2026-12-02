// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cams20200606.models;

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
 * {@link CopyTemplateResponseBody} extends {@link TeaModel}
 *
 * <p>CopyTemplateResponseBody</p>
 */
public class CopyTemplateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private CopyTemplateResponseBody(Builder builder) {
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

    public static CopyTemplateResponseBody create() {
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
    public Data getData() {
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
        private Data data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(CopyTemplateResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The access denial details.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The status code.</p>
         * 
         * <strong>example:</strong>
         * <p>Example value</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The returned message.</p>
         * 
         * <strong>example:</strong>
         * <p>Example value</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>Example value</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call was successful. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The call was successful.</li>
         * <li><strong>false</strong>: The call failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public CopyTemplateResponseBody build() {
            return new CopyTemplateResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CopyTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>CopyTemplateResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SceneTemplateCode")
        private String sceneTemplateCode;

        @com.aliyun.core.annotation.NameInMap("SceneTemplateName")
        private String sceneTemplateName;

        @com.aliyun.core.annotation.NameInMap("WhatsappCatagory")
        private String whatsappCatagory;

        private Data(Builder builder) {
            this.sceneTemplateCode = builder.sceneTemplateCode;
            this.sceneTemplateName = builder.sceneTemplateName;
            this.whatsappCatagory = builder.whatsappCatagory;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return sceneTemplateCode
         */
        public String getSceneTemplateCode() {
            return this.sceneTemplateCode;
        }

        /**
         * @return sceneTemplateName
         */
        public String getSceneTemplateName() {
            return this.sceneTemplateName;
        }

        /**
         * @return whatsappCatagory
         */
        public String getWhatsappCatagory() {
            return this.whatsappCatagory;
        }

        public static final class Builder {
            private String sceneTemplateCode; 
            private String sceneTemplateName; 
            private String whatsappCatagory; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.sceneTemplateCode = model.sceneTemplateCode;
                this.sceneTemplateName = model.sceneTemplateName;
                this.whatsappCatagory = model.whatsappCatagory;
            } 

            /**
             * <p>The template code.</p>
             * 
             * <strong>example:</strong>
             * <p>Example value</p>
             */
            public Builder sceneTemplateCode(String sceneTemplateCode) {
                this.sceneTemplateCode = sceneTemplateCode;
                return this;
            }

            /**
             * <p>The template name.</p>
             * 
             * <strong>example:</strong>
             * <p>Example value</p>
             */
            public Builder sceneTemplateName(String sceneTemplateName) {
                this.sceneTemplateName = sceneTemplateName;
                return this;
            }

            /**
             * <p>The WhatsApp category.</p>
             * 
             * <strong>example:</strong>
             * <p>Example value</p>
             */
            public Builder whatsappCatagory(String whatsappCatagory) {
                this.whatsappCatagory = whatsappCatagory;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
