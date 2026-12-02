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
 * {@link SendBatchCardSmsResponseBody} extends {@link TeaModel}
 *
 * <p>SendBatchCardSmsResponseBody</p>
 */
public class SendBatchCardSmsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private SendBatchCardSmsResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SendBatchCardSmsResponseBody create() {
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
     * @return data
     */
    public Data getData() {
        return this.data;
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
        private String code; 
        private Data data; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(SendBatchCardSmsResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The request status code.</p>
         * <ul>
         * <li>OK indicates that the request was successful.</li>
         * <li>For other error codes, see <a href="https://help.aliyun.com/document_detail/101346.html">API error codes</a>.</li>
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
         * <p>The returned data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A90E4451-FED7-49D2-87C8-00700A8C4D0D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call was successful. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: The call was successful.</p>
         * </li>
         * <li><p><strong>false</strong>: The call failed.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public SendBatchCardSmsResponseBody build() {
            return new SendBatchCardSmsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SendBatchCardSmsResponseBody} extends {@link TeaModel}
     *
     * <p>SendBatchCardSmsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizCardId")
        private String bizCardId;

        @com.aliyun.core.annotation.NameInMap("BizDigitalId")
        private String bizDigitalId;

        @com.aliyun.core.annotation.NameInMap("BizSmsId")
        private String bizSmsId;

        @com.aliyun.core.annotation.NameInMap("CardTmpState")
        private Integer cardTmpState;

        @com.aliyun.core.annotation.NameInMap("MediaMobiles")
        private String mediaMobiles;

        @com.aliyun.core.annotation.NameInMap("NotMediaMobiles")
        private String notMediaMobiles;

        private Data(Builder builder) {
            this.bizCardId = builder.bizCardId;
            this.bizDigitalId = builder.bizDigitalId;
            this.bizSmsId = builder.bizSmsId;
            this.cardTmpState = builder.cardTmpState;
            this.mediaMobiles = builder.mediaMobiles;
            this.notMediaMobiles = builder.notMediaMobiles;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return bizCardId
         */
        public String getBizCardId() {
            return this.bizCardId;
        }

        /**
         * @return bizDigitalId
         */
        public String getBizDigitalId() {
            return this.bizDigitalId;
        }

        /**
         * @return bizSmsId
         */
        public String getBizSmsId() {
            return this.bizSmsId;
        }

        /**
         * @return cardTmpState
         */
        public Integer getCardTmpState() {
            return this.cardTmpState;
        }

        /**
         * @return mediaMobiles
         */
        public String getMediaMobiles() {
            return this.mediaMobiles;
        }

        /**
         * @return notMediaMobiles
         */
        public String getNotMediaMobiles() {
            return this.notMediaMobiles;
        }

        public static final class Builder {
            private String bizCardId; 
            private String bizDigitalId; 
            private String bizSmsId; 
            private Integer cardTmpState; 
            private String mediaMobiles; 
            private String notMediaMobiles; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.bizCardId = model.bizCardId;
                this.bizDigitalId = model.bizDigitalId;
                this.bizSmsId = model.bizSmsId;
                this.cardTmpState = model.cardTmpState;
                this.mediaMobiles = model.mediaMobiles;
                this.notMediaMobiles = model.notMediaMobiles;
            } 

            /**
             * <p>The sending ID of the card message.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder bizCardId(String bizCardId) {
                this.bizCardId = bizCardId;
                return this;
            }

            /**
             * <p>The sending ID of the digital message.</p>
             * 
             * <strong>example:</strong>
             * <p>3214</p>
             */
            public Builder bizDigitalId(String bizDigitalId) {
                this.bizDigitalId = bizDigitalId;
                return this;
            }

            /**
             * <p>The sending ID of the text message.</p>
             * 
             * <strong>example:</strong>
             * <p>3256</p>
             */
            public Builder bizSmsId(String bizSmsId) {
                this.bizSmsId = bizSmsId;
                return this;
            }

            /**
             * <p>The review status of the card message template. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Under review.</li>
             * <li><strong>1</strong>: Approved.</li>
             * <li><strong>2</strong>: Rejected.<blockquote>
             * <p>Messages with rejected templates can be configured with a fallback process by using the <strong>FallbackType</strong> field.</p>
             * </blockquote>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder cardTmpState(Integer cardTmpState) {
                this.cardTmpState = cardTmpState;
                return this;
            }

            /**
             * <p>The phone numbers that received card messages.</p>
             * 
             * <strong>example:</strong>
             * <p>1390000****</p>
             */
            public Builder mediaMobiles(String mediaMobiles) {
                this.mediaMobiles = mediaMobiles;
                return this;
            }

            /**
             * <p>The phone numbers that fell back.</p>
             * 
             * <strong>example:</strong>
             * <p>1390000****</p>
             */
            public Builder notMediaMobiles(String notMediaMobiles) {
                this.notMediaMobiles = notMediaMobiles;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
