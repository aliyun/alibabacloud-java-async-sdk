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
 * {@link QueryRCSSendRecordsResponseBody} extends {@link TeaModel}
 *
 * <p>QueryRCSSendRecordsResponseBody</p>
 */
public class QueryRCSSendRecordsResponseBody extends TeaModel {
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

    private QueryRCSSendRecordsResponseBody(Builder builder) {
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

    public static QueryRCSSendRecordsResponseBody create() {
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

        private Builder(QueryRCSSendRecordsResponseBody model) {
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
         * <p>The returned data.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;PageNo&quot;: 1,
         *     &quot;PageSize&quot;: 20,
         *     &quot;Total&quot;: 6,
         *     &quot;List&quot;: [
         *       {
         *         &quot;SendTime&quot;: &quot;2026-11-25 13:25:00&quot;,
         *         &quot;SendStatus&quot;: &quot;SEND_FAILED&quot;,
         *         &quot;RcsTemplateCode&quot;: &quot;SMS_467355424&quot;,
         *         &quot;RcsSize&quot;: 2,
         *         &quot;RcsTemplateFormat&quot;: &quot;PLAIN_TEXT&quot;,
         *         &quot;SignName&quot;: &quot;[Alibaba Cloud Communications]&quot;,
         *         &quot;ErrCode&quot;: &quot;MK:0005&quot;,
         *         &quot;RcsId&quot;: &quot;110000001738186_1530887_TEST_RCS_MT_013&quot;,
         *         &quot;FallbackStatus&quot;: &quot;IN_PROGRESS&quot;,
         *         &quot;ReportTime&quot;: &quot;2026-11-25 13:25:20&quot;,
         *         &quot;ReadStatus&quot;: &quot;UNKNOWN&quot;,
         *         &quot;Content&quot;: &quot;5G message test-M-failed-falling back to digital SMS&quot;,
         *         &quot;SendType&quot;: &quot;REPLY&quot;,
         *         &quot;PhoneNumber&quot;: &quot;13612345678&quot;,
         *         &quot;OutId&quot;: &quot;TEST_RCS_M_20261125&quot;,
         *         &quot;FallbackType&quot;: &quot;DIGITAL_SMS&quot;,
         *         &quot;BizId&quot;: 811720287291026913,
         *         &quot;FallbackBizId&quot;: &quot;20261125DIGI0001&quot;,
         *         &quot;InReplyToRcsId&quot;: &quot;110000001738186_1530887_TEST_RCS_MT_011&quot;
         *       },
         *       {
         *         &quot;SendTime&quot;: &quot;2026-11-25 13:05:00&quot;,
         *         &quot;ReadTime&quot;: &quot;2026-11-25 13:06:00&quot;,
         *         &quot;SendStatus&quot;: &quot;SEND_SUCCESS&quot;,
         *         &quot;RcsTemplateCode&quot;: &quot;SMS_467355422&quot;,
         *         &quot;RcsSize&quot;: 1,
         *         &quot;RcsTemplateFormat&quot;: &quot;RCS&quot;,
         *         &quot;SignName&quot;: &quot;[Journey Ride-hailing]&quot;,
         *         &quot;ErrCode&quot;: &quot;DELIVERED&quot;,
         *         &quot;RcsId&quot;: &quot;110000001738186_1530887_TEST_RCS_MT_011&quot;,
         *         &quot;FallbackStatus&quot;: &quot;NO_NEED&quot;,
         *         &quot;ReportTime&quot;: &quot;2026-11-25 13:05:20&quot;,
         *         &quot;ReadStatus&quot;: &quot;READ&quot;,
         *         &quot;Content&quot;: &quot;5G message test-K-success-no fallback needed-read&quot;,
         *         &quot;SendType&quot;: &quot;INPUT&quot;,
         *         &quot;PhoneNumber&quot;: &quot;13800138000&quot;,
         *         &quot;OutId&quot;: &quot;TEST_RCS_K_20261125&quot;,
         *         &quot;BizId&quot;: 811720287291026911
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
         * <p>Indicates whether the request was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public QueryRCSSendRecordsResponseBody build() {
            return new QueryRCSSendRecordsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryRCSSendRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>QueryRCSSendRecordsResponseBody</p>
     */
    public static class List extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizId")
        private Long bizId;

        @com.aliyun.core.annotation.NameInMap("Content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("ErrCode")
        private String errCode;

        @com.aliyun.core.annotation.NameInMap("FallbackBizId")
        private String fallbackBizId;

        @com.aliyun.core.annotation.NameInMap("FallbackStatus")
        private String fallbackStatus;

        @com.aliyun.core.annotation.NameInMap("FallbackType")
        private String fallbackType;

        @com.aliyun.core.annotation.NameInMap("InReplyToRcsId")
        private String inReplyToRcsId;

        @com.aliyun.core.annotation.NameInMap("OutId")
        private String outId;

        @com.aliyun.core.annotation.NameInMap("PhoneNumber")
        private String phoneNumber;

        @com.aliyun.core.annotation.NameInMap("RcsId")
        private String rcsId;

        @com.aliyun.core.annotation.NameInMap("RcsSize")
        private Long rcsSize;

        @com.aliyun.core.annotation.NameInMap("RcsTemplateCode")
        private String rcsTemplateCode;

        @com.aliyun.core.annotation.NameInMap("RcsTemplateFormat")
        private String rcsTemplateFormat;

        @com.aliyun.core.annotation.NameInMap("ReadStatus")
        private String readStatus;

        @com.aliyun.core.annotation.NameInMap("ReadTime")
        private String readTime;

        @com.aliyun.core.annotation.NameInMap("ReportTime")
        private String reportTime;

        @com.aliyun.core.annotation.NameInMap("SendStatus")
        private String sendStatus;

        @com.aliyun.core.annotation.NameInMap("SendTime")
        private String sendTime;

        @com.aliyun.core.annotation.NameInMap("SendType")
        private String sendType;

        @com.aliyun.core.annotation.NameInMap("SignName")
        private String signName;

        private List(Builder builder) {
            this.bizId = builder.bizId;
            this.content = builder.content;
            this.errCode = builder.errCode;
            this.fallbackBizId = builder.fallbackBizId;
            this.fallbackStatus = builder.fallbackStatus;
            this.fallbackType = builder.fallbackType;
            this.inReplyToRcsId = builder.inReplyToRcsId;
            this.outId = builder.outId;
            this.phoneNumber = builder.phoneNumber;
            this.rcsId = builder.rcsId;
            this.rcsSize = builder.rcsSize;
            this.rcsTemplateCode = builder.rcsTemplateCode;
            this.rcsTemplateFormat = builder.rcsTemplateFormat;
            this.readStatus = builder.readStatus;
            this.readTime = builder.readTime;
            this.reportTime = builder.reportTime;
            this.sendStatus = builder.sendStatus;
            this.sendTime = builder.sendTime;
            this.sendType = builder.sendType;
            this.signName = builder.signName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static List create() {
            return builder().build();
        }

        /**
         * @return bizId
         */
        public Long getBizId() {
            return this.bizId;
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return errCode
         */
        public String getErrCode() {
            return this.errCode;
        }

        /**
         * @return fallbackBizId
         */
        public String getFallbackBizId() {
            return this.fallbackBizId;
        }

        /**
         * @return fallbackStatus
         */
        public String getFallbackStatus() {
            return this.fallbackStatus;
        }

        /**
         * @return fallbackType
         */
        public String getFallbackType() {
            return this.fallbackType;
        }

        /**
         * @return inReplyToRcsId
         */
        public String getInReplyToRcsId() {
            return this.inReplyToRcsId;
        }

        /**
         * @return outId
         */
        public String getOutId() {
            return this.outId;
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
         * @return rcsSize
         */
        public Long getRcsSize() {
            return this.rcsSize;
        }

        /**
         * @return rcsTemplateCode
         */
        public String getRcsTemplateCode() {
            return this.rcsTemplateCode;
        }

        /**
         * @return rcsTemplateFormat
         */
        public String getRcsTemplateFormat() {
            return this.rcsTemplateFormat;
        }

        /**
         * @return readStatus
         */
        public String getReadStatus() {
            return this.readStatus;
        }

        /**
         * @return readTime
         */
        public String getReadTime() {
            return this.readTime;
        }

        /**
         * @return reportTime
         */
        public String getReportTime() {
            return this.reportTime;
        }

        /**
         * @return sendStatus
         */
        public String getSendStatus() {
            return this.sendStatus;
        }

        /**
         * @return sendTime
         */
        public String getSendTime() {
            return this.sendTime;
        }

        /**
         * @return sendType
         */
        public String getSendType() {
            return this.sendType;
        }

        /**
         * @return signName
         */
        public String getSignName() {
            return this.signName;
        }

        public static final class Builder {
            private Long bizId; 
            private String content; 
            private String errCode; 
            private String fallbackBizId; 
            private String fallbackStatus; 
            private String fallbackType; 
            private String inReplyToRcsId; 
            private String outId; 
            private String phoneNumber; 
            private String rcsId; 
            private Long rcsSize; 
            private String rcsTemplateCode; 
            private String rcsTemplateFormat; 
            private String readStatus; 
            private String readTime; 
            private String reportTime; 
            private String sendStatus; 
            private String sendTime; 
            private String sendType; 
            private String signName; 

            private Builder() {
            } 

            private Builder(List model) {
                this.bizId = model.bizId;
                this.content = model.content;
                this.errCode = model.errCode;
                this.fallbackBizId = model.fallbackBizId;
                this.fallbackStatus = model.fallbackStatus;
                this.fallbackType = model.fallbackType;
                this.inReplyToRcsId = model.inReplyToRcsId;
                this.outId = model.outId;
                this.phoneNumber = model.phoneNumber;
                this.rcsId = model.rcsId;
                this.rcsSize = model.rcsSize;
                this.rcsTemplateCode = model.rcsTemplateCode;
                this.rcsTemplateFormat = model.rcsTemplateFormat;
                this.readStatus = model.readStatus;
                this.readTime = model.readTime;
                this.reportTime = model.reportTime;
                this.sendStatus = model.sendStatus;
                this.sendTime = model.sendTime;
                this.sendType = model.sendType;
                this.signName = model.signName;
            } 

            /**
             * <p>The ID of the send receipt, which is the send serial number.</p>
             * 
             * <strong>example:</strong>
             * <p>1000000001</p>
             */
            public Builder bizId(Long bizId) {
                this.bizId = bizId;
                return this;
            }

            /**
             * <p>The content of the message.</p>
             * 
             * <strong>example:</strong>
             * <p>Your verification code is 123456</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The error code for send exceptions.</p>
             * 
             * <strong>example:</strong>
             * <p>OK</p>
             */
            public Builder errCode(String errCode) {
                this.errCode = errCode;
                return this;
            }

            /**
             * <p>The serial number of the fallback SMS product.</p>
             * 
             * <strong>example:</strong>
             * <p>1000000002</p>
             */
            public Builder fallbackBizId(String fallbackBizId) {
                this.fallbackBizId = fallbackBizId;
                return this;
            }

            /**
             * <p>The fallback status. Valid values: NOT_SET, NOT_ENTERED, NO_NEED, SPECIFIC_EXCEPTION, TIMEOUT, SUCCESS, FAILED, and IN_PROGRESS.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder fallbackStatus(String fallbackStatus) {
                this.fallbackStatus = fallbackStatus;
                return this;
            }

            /**
             * <p>The type of the fallback SMS product. Valid values: CARD, DIGITAL_SMS, and SMS.</p>
             * 
             * <strong>example:</strong>
             * <p>SMS</p>
             */
            public Builder fallbackType(String fallbackType) {
                this.fallbackType = fallbackType;
                return this;
            }

            /**
             * <p>The ID of the 5G message being replied to. This value is NULL for proactively sent messages.</p>
             * 
             * <strong>example:</strong>
             * <p>8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c</p>
             */
            public Builder inReplyToRcsId(String inReplyToRcsId) {
                this.inReplyToRcsId = inReplyToRcsId;
                return this;
            }

            /**
             * <p>The custom serial number passed during sending.</p>
             * 
             * <strong>example:</strong>
             * <p>out-20261101-001</p>
             */
            public Builder outId(String outId) {
                this.outId = outId;
                return this;
            }

            /**
             * <p>The mobile phone number.</p>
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
             * <p>The number of messages. For text messages, every 210 bytes are counted as one message. For rich media messages, each request is counted as one message regardless of the content size.</p>
             * 
             * <strong>example:</strong>
             * <p>90</p>
             */
            public Builder rcsSize(Long rcsSize) {
                this.rcsSize = rcsSize;
                return this;
            }

            /**
             * <p>The code of the template used for the message.</p>
             * 
             * <strong>example:</strong>
             * <p>SMS_123456789</p>
             */
            public Builder rcsTemplateCode(String rcsTemplateCode) {
                this.rcsTemplateCode = rcsTemplateCode;
                return this;
            }

            /**
             * <p>The format of the template used for the message. Valid values: PLAIN_TEXT and MULTIMEDIA.</p>
             * 
             * <strong>example:</strong>
             * <p>PLAIN_TEXT</p>
             */
            public Builder rcsTemplateFormat(String rcsTemplateFormat) {
                this.rcsTemplateFormat = rcsTemplateFormat;
                return this;
            }

            /**
             * <p>The read status. Valid values: UNKNOWN and READ.</p>
             * 
             * <strong>example:</strong>
             * <p>READ</p>
             */
            public Builder readStatus(String readStatus) {
                this.readStatus = readStatus;
                return this;
            }

            /**
             * <p>The time when the message was read.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-01 10:05:00</p>
             */
            public Builder readTime(String readTime) {
                this.readTime = readTime;
                return this;
            }

            /**
             * <p>The time when the delivery report was received.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-01 10:00:10</p>
             */
            public Builder reportTime(String reportTime) {
                this.reportTime = reportTime;
                return this;
            }

            /**
             * <p>The send status. Valid values: SENDING, SEND_SUCCESS, and SEND_FAILED.</p>
             * 
             * <strong>example:</strong>
             * <p>SEND_SUCCESS</p>
             */
            public Builder sendStatus(String sendStatus) {
                this.sendStatus = sendStatus;
                return this;
            }

            /**
             * <p>The time when the message was sent.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-01 10:00:00</p>
             */
            public Builder sendTime(String sendTime) {
                this.sendTime = sendTime;
                return this;
            }

            /**
             * <p>The type of the sent message. Valid values: INPUT and REPLY.</p>
             * 
             * <strong>example:</strong>
             * <p>INPUT</p>
             */
            public Builder sendType(String sendType) {
                this.sendType = sendType;
                return this;
            }

            /**
             * <p>The message signature.</p>
             * 
             * <strong>example:</strong>
             * <p>[Test Signature]</p>
             */
            public Builder signName(String signName) {
                this.signName = signName;
                return this;
            }

            public List build() {
                return new List(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryRCSSendRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>QueryRCSSendRecordsResponseBody</p>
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
             *         &quot;SendTime&quot;: &quot;2026-11-25 13:25:00&quot;,
             *         &quot;SendStatus&quot;: &quot;SEND_FAILED&quot;,
             *         &quot;RcsTemplateCode&quot;: &quot;SMS_467355424&quot;,
             *         &quot;RcsSize&quot;: 2,
             *         &quot;RcsTemplateFormat&quot;: &quot;PLAIN_TEXT&quot;,
             *         &quot;SignName&quot;: &quot;[Alibaba Cloud Communications]&quot;,
             *         &quot;ErrCode&quot;: &quot;MK:0005&quot;,
             *         &quot;RcsId&quot;: &quot;110000001738186_1530887_TEST_RCS_MT_013&quot;,
             *         &quot;FallbackStatus&quot;: &quot;IN_PROGRESS&quot;,
             *         &quot;ReportTime&quot;: &quot;2026-11-25 13:25:20&quot;,
             *         &quot;ReadStatus&quot;: &quot;UNKNOWN&quot;,
             *         &quot;Content&quot;: &quot;5G message test-M-failed-falling back to digital SMS&quot;,
             *         &quot;SendType&quot;: &quot;REPLY&quot;,
             *         &quot;PhoneNumber&quot;: &quot;13612345678&quot;,
             *         &quot;OutId&quot;: &quot;TEST_RCS_M_20261125&quot;,
             *         &quot;FallbackType&quot;: &quot;DIGITAL_SMS&quot;,
             *         &quot;BizId&quot;: 811720287291026913,
             *         &quot;FallbackBizId&quot;: &quot;20261125DIGI0001&quot;,
             *         &quot;InReplyToRcsId&quot;: &quot;110000001738186_1530887_TEST_RCS_MT_011&quot;
             *       },
             *       {
             *         &quot;SendTime&quot;: &quot;2026-11-25 13:05:00&quot;,
             *         &quot;ReadTime&quot;: &quot;2026-11-25 13:06:00&quot;,
             *         &quot;SendStatus&quot;: &quot;SEND_SUCCESS&quot;,
             *         &quot;RcsTemplateCode&quot;: &quot;SMS_467355422&quot;,
             *         &quot;RcsSize&quot;: 1,
             *         &quot;RcsTemplateFormat&quot;: &quot;RCS&quot;,
             *         &quot;SignName&quot;: &quot;[Journey Ride-hailing]&quot;,
             *         &quot;ErrCode&quot;: &quot;DELIVERED&quot;,
             *         &quot;RcsId&quot;: &quot;110000001738186_1530887_TEST_RCS_MT_011&quot;,
             *         &quot;FallbackStatus&quot;: &quot;NO_NEED&quot;,
             *         &quot;ReportTime&quot;: &quot;2026-11-25 13:05:20&quot;,
             *         &quot;ReadStatus&quot;: &quot;READ&quot;,
             *         &quot;Content&quot;: &quot;5G message test-K-success-no fallback needed-read&quot;,
             *         &quot;SendType&quot;: &quot;INPUT&quot;,
             *         &quot;PhoneNumber&quot;: &quot;13800138000&quot;,
             *         &quot;OutId&quot;: &quot;TEST_RCS_K_20261125&quot;,
             *         &quot;BizId&quot;: 811720287291026911
             *       }
             *     ]</p>
             */
            public Builder list(java.util.List<List> list) {
                this.list = list;
                return this;
            }

            /**
             * <p>The current page number. Pages start from 1.</p>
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
