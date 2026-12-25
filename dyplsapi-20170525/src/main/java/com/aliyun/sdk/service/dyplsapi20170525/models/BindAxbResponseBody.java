// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dyplsapi20170525.models;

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
 * {@link BindAxbResponseBody} extends {@link TeaModel}
 *
 * <p>BindAxbResponseBody</p>
 */
public class BindAxbResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SecretBindDTO")
    private SecretBindDTO secretBindDTO;

    private BindAxbResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.secretBindDTO = builder.secretBindDTO;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BindAxbResponseBody create() {
        return builder().build();
    }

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
     * @return secretBindDTO
     */
    public SecretBindDTO getSecretBindDTO() {
        return this.secretBindDTO;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private String requestId; 
        private SecretBindDTO secretBindDTO; 

        private Builder() {
        } 

        private Builder(BindAxbResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.requestId = model.requestId;
            this.secretBindDTO = model.secretBindDTO;
        } 

        /**
         * <p>The request status code.</p>
         * <ul>
         * <li>A value of OK indicates that the request is successful.</li>
         * <li>For other error codes, see <a href="https://help.aliyun.com/document_detail/109196.html">Error codes</a>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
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
         * <p>9297B722-A016-43FB-B51A-E54050******</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The struct returned after the number is successfully bound.</p>
         */
        public Builder secretBindDTO(SecretBindDTO secretBindDTO) {
            this.secretBindDTO = secretBindDTO;
            return this;
        }

        public BindAxbResponseBody build() {
            return new BindAxbResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link BindAxbResponseBody} extends {@link TeaModel}
     *
     * <p>BindAxbResponseBody</p>
     */
    public static class SecretBindDTO extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Extension")
        private String extension;

        @com.aliyun.core.annotation.NameInMap("SecretNo")
        private String secretNo;

        @com.aliyun.core.annotation.NameInMap("SubsId")
        private String subsId;

        private SecretBindDTO(Builder builder) {
            this.extension = builder.extension;
            this.secretNo = builder.secretNo;
            this.subsId = builder.subsId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SecretBindDTO create() {
            return builder().build();
        }

        /**
         * @return extension
         */
        public String getExtension() {
            return this.extension;
        }

        /**
         * @return secretNo
         */
        public String getSecretNo() {
            return this.secretNo;
        }

        /**
         * @return subsId
         */
        public String getSubsId() {
            return this.subsId;
        }

        public static final class Builder {
            private String extension; 
            private String secretNo; 
            private String subsId; 

            private Builder() {
            } 

            private Builder(SecretBindDTO model) {
                this.extension = model.extension;
                this.secretNo = model.secretNo;
                this.subsId = model.subsId;
            } 

            /**
             * <p>This parameter is not applicable to the BindAxb operation. Ignore this response parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>130</p>
             */
            public Builder extension(String extension) {
                this.extension = extension;
                return this;
            }

            /**
             * <p>The purchased private number, which is Number X.</p>
             * 
             * <strong>example:</strong>
             * <p>171****1893</p>
             */
            public Builder secretNo(String secretNo) {
                this.secretNo = secretNo;
                return this;
            }

            /**
             * <p>The number binding ID.</p>
             * <blockquote>
             * <p>You can use the returned <strong>number binding ID</strong> to call the <a href="https://www.alibabacloud.com/help/en/pnp/developer-reference/api-dyplsapi-2017-05-25-querysubscriptiondetail">QuerySubscriptionDetail</a> operation to query the details of the number binding.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>100017838816****</p>
             */
            public Builder subsId(String subsId) {
                this.subsId = subsId;
                return this;
            }

            public SecretBindDTO build() {
                return new SecretBindDTO(this);
            } 

        } 

    }
}
