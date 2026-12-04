// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dm20151123.models;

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
 * {@link ListBlockSendingResponseBody} extends {@link TeaModel}
 *
 * <p>ListBlockSendingResponseBody</p>
 */
public class ListBlockSendingResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListBlockSendingResponseBody(Builder builder) {
        this.data = builder.data;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListBlockSendingResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListBlockSendingResponseBody model) {
            this.data = model.data;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>A list of data about unsubscribes or spam reports.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The maximum number of entries returned.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token to retrieve the next page of results. An empty string indicates that no more data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>xxxxyyyy</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>XXXXXXXX-XXXX-XXXX-XXXX-XXXXXXXXXXXX</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListBlockSendingResponseBody build() {
            return new ListBlockSendingResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListBlockSendingResponseBody} extends {@link TeaModel}
     *
     * <p>ListBlockSendingResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BlockEmail")
        private String blockEmail;

        @com.aliyun.core.annotation.NameInMap("BlockTime")
        private Integer blockTime;

        @com.aliyun.core.annotation.NameInMap("Reason")
        private Integer reason;

        @com.aliyun.core.annotation.NameInMap("SendTime")
        private Integer sendTime;

        @com.aliyun.core.annotation.NameInMap("SenderEmail")
        private String senderEmail;

        private Data(Builder builder) {
            this.blockEmail = builder.blockEmail;
            this.blockTime = builder.blockTime;
            this.reason = builder.reason;
            this.sendTime = builder.sendTime;
            this.senderEmail = builder.senderEmail;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return blockEmail
         */
        public String getBlockEmail() {
            return this.blockEmail;
        }

        /**
         * @return blockTime
         */
        public Integer getBlockTime() {
            return this.blockTime;
        }

        /**
         * @return reason
         */
        public Integer getReason() {
            return this.reason;
        }

        /**
         * @return sendTime
         */
        public Integer getSendTime() {
            return this.sendTime;
        }

        /**
         * @return senderEmail
         */
        public String getSenderEmail() {
            return this.senderEmail;
        }

        public static final class Builder {
            private String blockEmail; 
            private Integer blockTime; 
            private Integer reason; 
            private Integer sendTime; 
            private String senderEmail; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.blockEmail = model.blockEmail;
                this.blockTime = model.blockTime;
                this.reason = model.reason;
                this.sendTime = model.sendTime;
                this.senderEmail = model.senderEmail;
            } 

            /**
             * <p>The recipient email address.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:xxxx@rcpt.com">xxxx@rcpt.com</a></p>
             */
            public Builder blockEmail(String blockEmail) {
                this.blockEmail = blockEmail;
                return this;
            }

            /**
             * <p>The time the block was initiated.</p>
             * 
             * <strong>example:</strong>
             * <p>1723259364</p>
             */
            public Builder blockTime(Integer blockTime) {
                this.blockTime = blockTime;
                return this;
            }

            /**
             * <p>The reason for the block. The value is a bitset. The meaning of each bit is as follows:</p>
             * <ul>
             * <li><p>0: The reason is not specified.</p>
             * </li>
             * <li><p>1: The recipient is not interested in the content.</p>
             * </li>
             * <li><p>2: The content is repetitive.</p>
             * </li>
             * <li><p>3: The content is sent too frequently.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder reason(Integer reason) {
                this.reason = reason;
                return this;
            }

            /**
             * <p>The time the email was sent.</p>
             * 
             * <strong>example:</strong>
             * <p>1723249364</p>
             */
            public Builder sendTime(Integer sendTime) {
                this.sendTime = sendTime;
                return this;
            }

            /**
             * <p>The sender email address.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:xxxx@sender.com">xxxx@sender.com</a></p>
             */
            public Builder senderEmail(String senderEmail) {
                this.senderEmail = senderEmail;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
