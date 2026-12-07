// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ons20190214.models;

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
 * {@link OnsTopicListResponseBody} extends {@link TeaModel}
 *
 * <p>OnsTopicListResponseBody</p>
 */
public class OnsTopicListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private OnsTopicListResponseBody(Builder builder) {
        this.data = builder.data;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OnsTopicListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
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
        private Data data; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(OnsTopicListResponseBody model) {
            this.data = model.data;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * Data.
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The next token. If this parameter is empty, no next page exists. The client uses this value as the NextToken parameter for the next request.</p>
         * 
         * <strong>example:</strong>
         * <p>FFmyTO70tTpLG6I3FmYAXGKPd****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The common parameter. Each request ID is a unique parameter that remains active for troubleshooting and locating issues.</p>
         * 
         * <strong>example:</strong>
         * <p>4A978869-7681-4529-B470-107E1379****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public OnsTopicListResponseBody build() {
            return new OnsTopicListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link OnsTopicListResponseBody} extends {@link TeaModel}
     *
     * <p>OnsTopicListResponseBody</p>
     */
    public static class Tag extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Tag(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tag create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Tag model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * Key.
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * Value.
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tag build() {
                return new Tag(this);
            } 

        } 

    }
    /**
     * 
     * {@link OnsTopicListResponseBody} extends {@link TeaModel}
     *
     * <p>OnsTopicListResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Tag")
        private java.util.List<Tag> tag;

        private Tags(Builder builder) {
            this.tag = builder.tag;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return tag
         */
        public java.util.List<Tag> getTag() {
            return this.tag;
        }

        public static final class Builder {
            private java.util.List<Tag> tag; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.tag = model.tag;
            } 

            /**
             * Tag.
             */
            public Builder tag(java.util.List<Tag> tag) {
                this.tag = tag;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
    /**
     * 
     * {@link OnsTopicListResponseBody} extends {@link TeaModel}
     *
     * <p>OnsTopicListResponseBody</p>
     */
    public static class PublishInfoDo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("IndependentNaming")
        private Boolean independentNaming;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("MessageType")
        private Integer messageType;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("Relation")
        private Integer relation;

        @com.aliyun.core.annotation.NameInMap("RelationName")
        private String relationName;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        @com.aliyun.core.annotation.NameInMap("ServiceStatus")
        private Integer serviceStatus;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private Tags tags;

        @com.aliyun.core.annotation.NameInMap("Topic")
        private String topic;

        private PublishInfoDo(Builder builder) {
            this.createTime = builder.createTime;
            this.independentNaming = builder.independentNaming;
            this.instanceId = builder.instanceId;
            this.messageType = builder.messageType;
            this.owner = builder.owner;
            this.relation = builder.relation;
            this.relationName = builder.relationName;
            this.remark = builder.remark;
            this.serviceStatus = builder.serviceStatus;
            this.tags = builder.tags;
            this.topic = builder.topic;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PublishInfoDo create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
        }

        /**
         * @return independentNaming
         */
        public Boolean getIndependentNaming() {
            return this.independentNaming;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return messageType
         */
        public Integer getMessageType() {
            return this.messageType;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return relation
         */
        public Integer getRelation() {
            return this.relation;
        }

        /**
         * @return relationName
         */
        public String getRelationName() {
            return this.relationName;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        /**
         * @return serviceStatus
         */
        public Integer getServiceStatus() {
            return this.serviceStatus;
        }

        /**
         * @return tags
         */
        public Tags getTags() {
            return this.tags;
        }

        /**
         * @return topic
         */
        public String getTopic() {
            return this.topic;
        }

        public static final class Builder {
            private Long createTime; 
            private Boolean independentNaming; 
            private String instanceId; 
            private Integer messageType; 
            private String owner; 
            private Integer relation; 
            private String relationName; 
            private String remark; 
            private Integer serviceStatus; 
            private Tags tags; 
            private String topic; 

            private Builder() {
            } 

            private Builder(PublishInfoDo model) {
                this.createTime = model.createTime;
                this.independentNaming = model.independentNaming;
                this.instanceId = model.instanceId;
                this.messageType = model.messageType;
                this.owner = model.owner;
                this.relation = model.relation;
                this.relationName = model.relationName;
                this.remark = model.remark;
                this.serviceStatus = model.serviceStatus;
                this.tags = model.tags;
                this.topic = model.topic;
            } 

            /**
             * CreateTime.
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * IndependentNaming.
             */
            public Builder independentNaming(Boolean independentNaming) {
                this.independentNaming = independentNaming;
                return this;
            }

            /**
             * InstanceId.
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * MessageType.
             */
            public Builder messageType(Integer messageType) {
                this.messageType = messageType;
                return this;
            }

            /**
             * Owner.
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * Relation.
             */
            public Builder relation(Integer relation) {
                this.relation = relation;
                return this;
            }

            /**
             * RelationName.
             */
            public Builder relationName(String relationName) {
                this.relationName = relationName;
                return this;
            }

            /**
             * Remark.
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            /**
             * ServiceStatus.
             */
            public Builder serviceStatus(Integer serviceStatus) {
                this.serviceStatus = serviceStatus;
                return this;
            }

            /**
             * Tags.
             */
            public Builder tags(Tags tags) {
                this.tags = tags;
                return this;
            }

            /**
             * Topic.
             */
            public Builder topic(String topic) {
                this.topic = topic;
                return this;
            }

            public PublishInfoDo build() {
                return new PublishInfoDo(this);
            } 

        } 

    }
    /**
     * 
     * {@link OnsTopicListResponseBody} extends {@link TeaModel}
     *
     * <p>OnsTopicListResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PublishInfoDo")
        private java.util.List<PublishInfoDo> publishInfoDo;

        private Data(Builder builder) {
            this.publishInfoDo = builder.publishInfoDo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return publishInfoDo
         */
        public java.util.List<PublishInfoDo> getPublishInfoDo() {
            return this.publishInfoDo;
        }

        public static final class Builder {
            private java.util.List<PublishInfoDo> publishInfoDo; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.publishInfoDo = model.publishInfoDo;
            } 

            /**
             * PublishInfoDo.
             */
            public Builder publishInfoDo(java.util.List<PublishInfoDo> publishInfoDo) {
                this.publishInfoDo = publishInfoDo;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
