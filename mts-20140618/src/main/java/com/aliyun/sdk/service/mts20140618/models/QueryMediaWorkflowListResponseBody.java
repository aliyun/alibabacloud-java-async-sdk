// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mts20140618.models;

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
 * {@link QueryMediaWorkflowListResponseBody} extends {@link TeaModel}
 *
 * <p>QueryMediaWorkflowListResponseBody</p>
 */
public class QueryMediaWorkflowListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MediaWorkflowList")
    private MediaWorkflowList mediaWorkflowList;

    @com.aliyun.core.annotation.NameInMap("NonExistMediaWorkflowIds")
    private NonExistMediaWorkflowIds nonExistMediaWorkflowIds;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private QueryMediaWorkflowListResponseBody(Builder builder) {
        this.mediaWorkflowList = builder.mediaWorkflowList;
        this.nonExistMediaWorkflowIds = builder.nonExistMediaWorkflowIds;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryMediaWorkflowListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return mediaWorkflowList
     */
    public MediaWorkflowList getMediaWorkflowList() {
        return this.mediaWorkflowList;
    }

    /**
     * @return nonExistMediaWorkflowIds
     */
    public NonExistMediaWorkflowIds getNonExistMediaWorkflowIds() {
        return this.nonExistMediaWorkflowIds;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private MediaWorkflowList mediaWorkflowList; 
        private NonExistMediaWorkflowIds nonExistMediaWorkflowIds; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(QueryMediaWorkflowListResponseBody model) {
            this.mediaWorkflowList = model.mediaWorkflowList;
            this.nonExistMediaWorkflowIds = model.nonExistMediaWorkflowIds;
            this.requestId = model.requestId;
        } 

        /**
         * MediaWorkflowList.
         */
        public Builder mediaWorkflowList(MediaWorkflowList mediaWorkflowList) {
            this.mediaWorkflowList = mediaWorkflowList;
            return this;
        }

        /**
         * NonExistMediaWorkflowIds.
         */
        public Builder nonExistMediaWorkflowIds(NonExistMediaWorkflowIds nonExistMediaWorkflowIds) {
            this.nonExistMediaWorkflowIds = nonExistMediaWorkflowIds;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>16CD0CDD-457E-420D-1234-8385075A618B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public QueryMediaWorkflowListResponseBody build() {
            return new QueryMediaWorkflowListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryMediaWorkflowListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryMediaWorkflowListResponseBody</p>
     */
    public static class MediaWorkflow extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("MediaWorkflowId")
        private String mediaWorkflowId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("State")
        private String state;

        @com.aliyun.core.annotation.NameInMap("Topology")
        private String topology;

        @com.aliyun.core.annotation.NameInMap("TriggerMode")
        private String triggerMode;

        private MediaWorkflow(Builder builder) {
            this.creationTime = builder.creationTime;
            this.mediaWorkflowId = builder.mediaWorkflowId;
            this.name = builder.name;
            this.state = builder.state;
            this.topology = builder.topology;
            this.triggerMode = builder.triggerMode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MediaWorkflow create() {
            return builder().build();
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return mediaWorkflowId
         */
        public String getMediaWorkflowId() {
            return this.mediaWorkflowId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        /**
         * @return topology
         */
        public String getTopology() {
            return this.topology;
        }

        /**
         * @return triggerMode
         */
        public String getTriggerMode() {
            return this.triggerMode;
        }

        public static final class Builder {
            private String creationTime; 
            private String mediaWorkflowId; 
            private String name; 
            private String state; 
            private String topology; 
            private String triggerMode; 

            private Builder() {
            } 

            private Builder(MediaWorkflow model) {
                this.creationTime = model.creationTime;
                this.mediaWorkflowId = model.mediaWorkflowId;
                this.name = model.name;
                this.state = model.state;
                this.topology = model.topology;
                this.triggerMode = model.triggerMode;
            } 

            /**
             * CreationTime.
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * MediaWorkflowId.
             */
            public Builder mediaWorkflowId(String mediaWorkflowId) {
                this.mediaWorkflowId = mediaWorkflowId;
                return this;
            }

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * State.
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * Topology.
             */
            public Builder topology(String topology) {
                this.topology = topology;
                return this;
            }

            /**
             * TriggerMode.
             */
            public Builder triggerMode(String triggerMode) {
                this.triggerMode = triggerMode;
                return this;
            }

            public MediaWorkflow build() {
                return new MediaWorkflow(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryMediaWorkflowListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryMediaWorkflowListResponseBody</p>
     */
    public static class MediaWorkflowList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MediaWorkflow")
        private java.util.List<MediaWorkflow> mediaWorkflow;

        private MediaWorkflowList(Builder builder) {
            this.mediaWorkflow = builder.mediaWorkflow;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MediaWorkflowList create() {
            return builder().build();
        }

        /**
         * @return mediaWorkflow
         */
        public java.util.List<MediaWorkflow> getMediaWorkflow() {
            return this.mediaWorkflow;
        }

        public static final class Builder {
            private java.util.List<MediaWorkflow> mediaWorkflow; 

            private Builder() {
            } 

            private Builder(MediaWorkflowList model) {
                this.mediaWorkflow = model.mediaWorkflow;
            } 

            /**
             * MediaWorkflow.
             */
            public Builder mediaWorkflow(java.util.List<MediaWorkflow> mediaWorkflow) {
                this.mediaWorkflow = mediaWorkflow;
                return this;
            }

            public MediaWorkflowList build() {
                return new MediaWorkflowList(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryMediaWorkflowListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryMediaWorkflowListResponseBody</p>
     */
    public static class NonExistMediaWorkflowIds extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MediaWorkflowId")
        private java.util.List<String> mediaWorkflowId;

        private NonExistMediaWorkflowIds(Builder builder) {
            this.mediaWorkflowId = builder.mediaWorkflowId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NonExistMediaWorkflowIds create() {
            return builder().build();
        }

        /**
         * @return mediaWorkflowId
         */
        public java.util.List<String> getMediaWorkflowId() {
            return this.mediaWorkflowId;
        }

        public static final class Builder {
            private java.util.List<String> mediaWorkflowId; 

            private Builder() {
            } 

            private Builder(NonExistMediaWorkflowIds model) {
                this.mediaWorkflowId = model.mediaWorkflowId;
            } 

            /**
             * MediaWorkflowId.
             */
            public Builder mediaWorkflowId(java.util.List<String> mediaWorkflowId) {
                this.mediaWorkflowId = mediaWorkflowId;
                return this;
            }

            public NonExistMediaWorkflowIds build() {
                return new NonExistMediaWorkflowIds(this);
            } 

        } 

    }
}
