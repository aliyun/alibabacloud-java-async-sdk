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
 * {@link QueryRCSUpRecordsResponseBody} extends {@link TeaModel}
 *
 * <p>QueryRCSUpRecordsResponseBody</p>
 */
public class QueryRCSUpRecordsResponseBody extends TeaModel {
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

    private QueryRCSUpRecordsResponseBody(Builder builder) {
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

    public static QueryRCSUpRecordsResponseBody create() {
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

        private Builder(QueryRCSUpRecordsResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The system parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>NONE</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The response code.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The response data.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;PageNo&quot;: 1,
         *     &quot;PageSize&quot;: 20,
         *     &quot;Total&quot;: 1,
         *     &quot;List&quot;: [
         *       {
         *         &quot;PhoneNumber&quot;: &quot;13500012345&quot;,
         *         &quot;SignName&quot;: &quot;[Test signature]&quot;,
         *         &quot;TemplateCode&quot;: &quot;SMS_123456789&quot;,
         *         &quot;SendTime&quot;: &quot;2026-11-01 10:00:10&quot;,
         *         &quot;UpType&quot;: &quot;INPUT&quot;,
         *         &quot;Content&quot;: &quot;Hello&quot;,
         *         &quot;RcsId&quot;: &quot;8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c&quot;,
         *         &quot;InReplyToRcsId&quot;: &quot;8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c&quot;
         *       }
         *     ]
         *   }</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The response message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>7d3f9c2a-1b2c-4d5e-8f90-123456789abc</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public QueryRCSUpRecordsResponseBody build() {
            return new QueryRCSUpRecordsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryRCSUpRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>QueryRCSUpRecordsResponseBody</p>
     */
    public static class List extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("InReplyToRcsId")
        private String inReplyToRcsId;

        @com.aliyun.core.annotation.NameInMap("PhoneNumber")
        private String phoneNumber;

        @com.aliyun.core.annotation.NameInMap("RcsId")
        private String rcsId;

        @com.aliyun.core.annotation.NameInMap("SendTime")
        private String sendTime;

        @com.aliyun.core.annotation.NameInMap("SignName")
        private String signName;

        @com.aliyun.core.annotation.NameInMap("TemplateCode")
        private String templateCode;

        @com.aliyun.core.annotation.NameInMap("UpType")
        private String upType;

        private List(Builder builder) {
            this.content = builder.content;
            this.inReplyToRcsId = builder.inReplyToRcsId;
            this.phoneNumber = builder.phoneNumber;
            this.rcsId = builder.rcsId;
            this.sendTime = builder.sendTime;
            this.signName = builder.signName;
            this.templateCode = builder.templateCode;
            this.upType = builder.upType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static List create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return inReplyToRcsId
         */
        public String getInReplyToRcsId() {
            return this.inReplyToRcsId;
        }

        /**
         * @return phoneNumber
         */
        public String getPhoneNumber() {
            return this.phoneNumber;
        }

        /**
         * @return rcsId
         */
        public String getRcsId() {
            return this.rcsId;
        }

        /**
         * @return sendTime
         */
        public String getSendTime() {
            return this.sendTime;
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
         * @return upType
         */
        public String getUpType() {
            return this.upType;
        }

        public static final class Builder {
            private String content; 
            private String inReplyToRcsId; 
            private String phoneNumber; 
            private String rcsId; 
            private String sendTime; 
            private String signName; 
            private String templateCode; 
            private String upType; 

            private Builder() {
            } 

            private Builder(List model) {
                this.content = model.content;
                this.inReplyToRcsId = model.inReplyToRcsId;
                this.phoneNumber = model.phoneNumber;
                this.rcsId = model.rcsId;
                this.sendTime = model.sendTime;
                this.signName = model.signName;
                this.templateCode = model.templateCode;
                this.upType = model.upType;
            } 

            /**
             * <p>The message content.</p>
             * 
             * <strong>example:</strong>
             * <p>Hello</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The ID of the replied 5G message. The value is null for proactively sent messages.</p>
             * 
             * <strong>example:</strong>
             * <p>8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c</p>
             */
            public Builder inReplyToRcsId(String inReplyToRcsId) {
                this.inReplyToRcsId = inReplyToRcsId;
                return this;
            }

            /**
             * <p>The phone number.</p>
             * 
             * <strong>example:</strong>
             * <p>13500012345</p>
             */
            public Builder phoneNumber(String phoneNumber) {
                this.phoneNumber = phoneNumber;
                return this;
            }

            /**
             * <p>The globally unique ID of the 5G message.</p>
             * 
             * <strong>example:</strong>
             * <p>8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c</p>
             */
            public Builder rcsId(String rcsId) {
                this.rcsId = rcsId;
                return this;
            }

            /**
             * <p>The time when the upstream message is sent from the terminal.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-01 10:00:10</p>
             */
            public Builder sendTime(String sendTime) {
                this.sendTime = sendTime;
                return this;
            }

            /**
             * <p>The signature content.</p>
             * 
             * <strong>example:</strong>
             * <p>[Test signature]</p>
             */
            public Builder signName(String signName) {
                this.signName = signName;
                return this;
            }

            /**
             * <p>The template code corresponding to the InReplyToRcsId of the upstream record, if applicable.</p>
             * 
             * <strong>example:</strong>
             * <p>SMS_123456789</p>
             */
            public Builder templateCode(String templateCode) {
                this.templateCode = templateCode;
                return this;
            }

            /**
             * <p>The upstream type. Valid values: INPUT (user-initiated input), REPLY (quick reply by the user), and ACTION (user click interaction).</p>
             * 
             * <strong>example:</strong>
             * <p>INPUT</p>
             */
            public Builder upType(String upType) {
                this.upType = upType;
                return this;
            }

            public List build() {
                return new List(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryRCSUpRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>QueryRCSUpRecordsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("List")
        private java.util.List<List> list;

        @com.aliyun.core.annotation.NameInMap("PageNo")
        private Long pageNo;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Long pageSize;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Long total;

        private Data(Builder builder) {
            this.list = builder.list;
            this.pageNo = builder.pageNo;
            this.pageSize = builder.pageSize;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return list
         */
        public java.util.List<List> getList() {
            return this.list;
        }

        /**
         * @return pageNo
         */
        public Long getPageNo() {
            return this.pageNo;
        }

        /**
         * @return pageSize
         */
        public Long getPageSize() {
            return this.pageSize;
        }

        /**
         * @return total
         */
        public Long getTotal() {
            return this.total;
        }

        public static final class Builder {
            private java.util.List<List> list; 
            private Long pageNo; 
            private Long pageSize; 
            private Long total; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.list = model.list;
                this.pageNo = model.pageNo;
                this.pageSize = model.pageSize;
                this.total = model.total;
            } 

            /**
             * <p>The list of records.</p>
             * 
             * <strong>example:</strong>
             * <p>[
             *       {
             *         &quot;PhoneNumber&quot;: &quot;13500012345&quot;,
             *         &quot;SignName&quot;: &quot;[Test signature]&quot;,
             *         &quot;TemplateCode&quot;: &quot;SMS_123456789&quot;,
             *         &quot;SendTime&quot;: &quot;2026-11-01 10:00:10&quot;,
             *         &quot;UpType&quot;: &quot;INPUT&quot;,
             *         &quot;Content&quot;: &quot;Hello&quot;,
             *         &quot;RcsId&quot;: &quot;8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c&quot;,
             *         &quot;InReplyToRcsId&quot;: &quot;8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c&quot;
             *       }
             *     ]</p>
             */
            public Builder list(java.util.List<List> list) {
                this.list = list;
                return this;
            }

            /**
             * <p>The current page number, starting from 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNo(Long pageNo) {
                this.pageNo = pageNo;
                return this;
            }

            /**
             * <p>The number of entries per page.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder pageSize(Long pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of records.</p>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder total(Long total) {
                this.total = total;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
