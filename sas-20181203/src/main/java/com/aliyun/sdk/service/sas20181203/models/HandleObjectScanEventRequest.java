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
 * {@link HandleObjectScanEventRequest} extends {@link RequestModel}
 *
 * <p>HandleObjectScanEventRequest</p>
 */
public class HandleObjectScanEventRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BatchType")
    private String batchType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EventId")
    private String eventId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EventIdList")
    private java.util.List<Long> eventIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RuleConditionList")
    private java.util.List<RuleConditionList> ruleConditionList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private Integer status;

    private HandleObjectScanEventRequest(Builder builder) {
        super(builder);
        this.batchType = builder.batchType;
        this.eventId = builder.eventId;
        this.eventIdList = builder.eventIdList;
        this.lang = builder.lang;
        this.remark = builder.remark;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.ruleConditionList = builder.ruleConditionList;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static HandleObjectScanEventRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return batchType
     */
    public String getBatchType() {
        return this.batchType;
    }

    /**
     * @return eventId
     */
    public String getEventId() {
        return this.eventId;
    }

    /**
     * @return eventIdList
     */
    public java.util.List<Long> getEventIdList() {
        return this.eventIdList;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return remark
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return ruleConditionList
     */
    public java.util.List<RuleConditionList> getRuleConditionList() {
        return this.ruleConditionList;
    }

    /**
     * @return status
     */
    public Integer getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<HandleObjectScanEventRequest, Builder> {
        private String batchType; 
        private String eventId; 
        private java.util.List<Long> eventIdList; 
        private String lang; 
        private String remark; 
        private Long resourceDirectoryAccountId; 
        private java.util.List<RuleConditionList> ruleConditionList; 
        private Integer status; 

        private Builder() {
            super();
        } 

        private Builder(HandleObjectScanEventRequest request) {
            super(request);
            this.batchType = request.batchType;
            this.eventId = request.eventId;
            this.eventIdList = request.eventIdList;
            this.lang = request.lang;
            this.remark = request.remark;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.ruleConditionList = request.ruleConditionList;
            this.status = request.status;
        } 

        /**
         * <p>The batch processing type for similar alerts. Valid values:</p>
         * <ul>
         * <li><strong>sha256</strong>: By file content.</li>
         * <li><strong>eventName</strong>: By alert name.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>sha256</p>
         */
        public Builder batchType(String batchType) {
            this.putQueryParameter("BatchType", batchType);
            this.batchType = batchType;
            return this;
        }

        /**
         * <p>The event ID. You must specify at least one of the EventId and EventIdList parameters to identify the target scan event to process.</p>
         * 
         * <strong>example:</strong>
         * <p>81****</p>
         */
        public Builder eventId(String eventId) {
            this.putQueryParameter("EventId", eventId);
            this.eventId = eventId;
            return this;
        }

        /**
         * <p>The list of event IDs. You must specify at least one of the EventId and EventIdList parameters to identify the target scan event to process.</p>
         */
        public Builder eventIdList(java.util.List<Long> eventIdList) {
            this.putQueryParameter("EventIdList", eventIdList);
            this.eventIdList = eventIdList;
            return this;
        }

        /**
         * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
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
         * <p>The remark.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder remark(String remark) {
            this.putQueryParameter("Remark", remark);
            this.remark = remark;
            return this;
        }

        /**
         * ResourceDirectoryAccountId.
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The list of whitelist rules. This parameter is valid only when the alert is whitelisted.</p>
         */
        public Builder ruleConditionList(java.util.List<RuleConditionList> ruleConditionList) {
            this.putQueryParameter("RuleConditionList", ruleConditionList);
            this.ruleConditionList = ruleConditionList;
            return this;
        }

        /**
         * <p>The target status. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Unprocessed.</li>
         * <li><strong>1</strong>: Manually processed.</li>
         * <li><strong>2</strong>: Whitelisted.</li>
         * <li><strong>3</strong>: Ignored.</li>
         * <li><strong>4</strong>: Access denied.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder status(Integer status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public HandleObjectScanEventRequest build() {
            return new HandleObjectScanEventRequest(this);
        } 

    } 

    /**
     * 
     * {@link HandleObjectScanEventRequest} extends {@link TeaModel}
     *
     * <p>HandleObjectScanEventRequest</p>
     */
    public static class RuleConditionList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Operate")
        private String operate;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private RuleConditionList(Builder builder) {
            this.key = builder.key;
            this.operate = builder.operate;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RuleConditionList create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return operate
         */
        public String getOperate() {
            return this.operate;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String operate; 
            private String value; 

            private Builder() {
            } 

            private Builder(RuleConditionList model) {
                this.key = model.key;
                this.operate = model.operate;
                this.value = model.value;
            } 

            /**
             * <p>The whitelist field. Valid values:</p>
             * <ul>
             * <li><strong>ossKey</strong>: File path.</li>
             * <li><strong>bucketName</strong>: Bucket name.</li>
             * <li><strong>md5</strong>: File MD5.</li>
             * <li><strong>sha256</strong>: File SHA-256.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ossKey</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The operator. Valid values:</p>
             * <ul>
             * <li><strong>contains</strong>: Contains.</li>
             * <li><strong>not_contains</strong>: Does not contain.</li>
             * <li><strong>str_equal</strong>: Equals.</li>
             * <li><strong>str_not_equal</strong>: Does not equal.</li>
             * <li><strong>regex</strong>: Regular expression.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>contains</p>
             */
            public Builder operate(String operate) {
                this.operate = operate;
                return this;
            }

            /**
             * <p>The value to match.</p>
             * 
             * <strong>example:</strong>
             * <p>sshe</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public RuleConditionList build() {
                return new RuleConditionList(this);
            } 

        } 

    }
}
