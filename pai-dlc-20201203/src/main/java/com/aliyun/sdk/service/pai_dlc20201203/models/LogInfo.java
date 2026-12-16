// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link LogInfo} extends {@link TeaModel}
 *
 * <p>LogInfo</p>
 */
public class LogInfo extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Content")
    private String content;

    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("IsTruncated")
    private Boolean isTruncated;

    @com.aliyun.core.annotation.NameInMap("PodId")
    private String podId;

    @com.aliyun.core.annotation.NameInMap("PodUid")
    private String podUid;

    @com.aliyun.core.annotation.NameInMap("Source")
    private String source;

    @com.aliyun.core.annotation.NameInMap("Time")
    private String time;

    private LogInfo(Builder builder) {
        this.content = builder.content;
        this.id = builder.id;
        this.isTruncated = builder.isTruncated;
        this.podId = builder.podId;
        this.podUid = builder.podUid;
        this.source = builder.source;
        this.time = builder.time;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static LogInfo create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return content
     */
    public String getContent() {
        return this.content;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return isTruncated
     */
    public Boolean getIsTruncated() {
        return this.isTruncated;
    }

    /**
     * @return podId
     */
    public String getPodId() {
        return this.podId;
    }

    /**
     * @return podUid
     */
    public String getPodUid() {
        return this.podUid;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    /**
     * @return time
     */
    public String getTime() {
        return this.time;
    }

    public static final class Builder {
        private String content; 
        private String id; 
        private Boolean isTruncated; 
        private String podId; 
        private String podUid; 
        private String source; 
        private String time; 

        private Builder() {
        } 

        private Builder(LogInfo model) {
            this.content = model.content;
            this.id = model.id;
            this.isTruncated = model.isTruncated;
            this.podId = model.podId;
            this.podUid = model.podUid;
            this.source = model.source;
            this.time = model.time;
        } 

        /**
         * <p>The text content of the log.</p>
         * 
         * <strong>example:</strong>
         * <p>Network is under initialization...</p>
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * <p>The ID of the log, which is used to retrieve the related context.</p>
         * 
         * <strong>example:</strong>
         * <p>4|xxxxxx|x|x%xxxxxx-x</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>Indicates whether the log is truncated. A value of true indicates that the log is truncated. A value of false indicates that the log is not truncated.</p>
         */
        public Builder isTruncated(Boolean isTruncated) {
            this.isTruncated = isTruncated;
            return this;
        }

        /**
         * <p>The ID of the pod to which the log belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>dlcxxxxx-master-0</p>
         */
        public Builder podId(String podId) {
            this.podId = podId;
            return this;
        }

        /**
         * <p>The UID of the pod to which the log belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>94a7cc7c-xxxx-xxxxx-xxxx-xxxxxx</p>
         */
        public Builder podUid(String podUid) {
            this.podUid = podUid;
            return this;
        }

        /**
         * <p>The source of the log.</p>
         * 
         * <strong>example:</strong>
         * <p>stderr</p>
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        /**
         * <p>The timestamp of the log in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-11-21T02:59:42Z</p>
         */
        public Builder time(String time) {
            this.time = time;
            return this;
        }

        public LogInfo build() {
            return new LogInfo(this);
        } 

    } 

}
