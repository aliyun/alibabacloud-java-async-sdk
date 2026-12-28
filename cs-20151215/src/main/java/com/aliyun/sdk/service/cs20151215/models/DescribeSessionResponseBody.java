// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cs20151215.models;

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
 * {@link DescribeSessionResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSessionResponseBody</p>
 */
public class DescribeSessionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("abstract")
    private java.util.Map<String, ?> _abstract;

    @com.aliyun.core.annotation.NameInMap("context")
    private java.util.Map<String, ?> context;

    @com.aliyun.core.annotation.NameInMap("create_time")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("mode")
    private String mode;

    @com.aliyun.core.annotation.NameInMap("session_id")
    private String sessionId;

    @com.aliyun.core.annotation.NameInMap("source")
    private String source;

    @com.aliyun.core.annotation.NameInMap("title")
    private String title;

    @com.aliyun.core.annotation.NameInMap("update_time")
    private String updateTime;

    private DescribeSessionResponseBody(Builder builder) {
        this._abstract = builder._abstract;
        this.context = builder.context;
        this.createTime = builder.createTime;
        this.mode = builder.mode;
        this.sessionId = builder.sessionId;
        this.source = builder.source;
        this.title = builder.title;
        this.updateTime = builder.updateTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSessionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return _abstract
     */
    public java.util.Map<String, ?> get_abstract() {
        return this._abstract;
    }

    /**
     * @return context
     */
    public java.util.Map<String, ?> getContext() {
        return this.context;
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return mode
     */
    public String getMode() {
        return this.mode;
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * @return updateTime
     */
    public String getUpdateTime() {
        return this.updateTime;
    }

    public static final class Builder {
        private java.util.Map<String, ?> _abstract; 
        private java.util.Map<String, ?> context; 
        private String createTime; 
        private String mode; 
        private String sessionId; 
        private String source; 
        private String title; 
        private String updateTime; 

        private Builder() {
        } 

        private Builder(DescribeSessionResponseBody model) {
            this._abstract = model._abstract;
            this.context = model.context;
            this.createTime = model.createTime;
            this.mode = model.mode;
            this.sessionId = model.sessionId;
            this.source = model.source;
            this.title = model.title;
            this.updateTime = model.updateTime;
        } 

        /**
         * <p>The session summary. The content varies depending on the session source and may be empty if no summary is generated.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;title&quot;:&quot;Query cluster status&quot;}</p>
         */
        public Builder _abstract(java.util.Map<String, ?> _abstract) {
            this._abstract = _abstract;
            return this;
        }

        /**
         * <p>The context provided when the session is created, such as the cluster ID. The specific fields depend on the session scenario and may be empty if not provided.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cluster_id&quot;:&quot;c0123456789abcdef0123456789abcdef&quot;}</p>
         */
        public Builder context(java.util.Map<String, ?> context) {
            this.context = context;
            return this;
        }

        /**
         * <p>The time when the session was created, in RFC 3339 format and UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-22T05:56:09Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The session mode. agent indicates agent mode, and chat indicates conversation mode.</p>
         * 
         * <strong>example:</strong>
         * <p>agent</p>
         */
        public Builder mode(String mode) {
            this.mode = mode;
            return this;
        }

        /**
         * <p>The session ID, which is the same as the SessionID in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>3ab93bc4c0f842f18f12db2ea11cbfa7</p>
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>The session source, which may be empty. To confirm the source, call ListSessions and check the source field of the corresponding session.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        /**
         * <p>The session title.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;Help me diagnose the cluster&quot;</p>
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * <p>The time when the session was last updated, in RFC 3339 format and UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-22T05:56:09Z</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        public DescribeSessionResponseBody build() {
            return new DescribeSessionResponseBody(this);
        } 

    } 

}
