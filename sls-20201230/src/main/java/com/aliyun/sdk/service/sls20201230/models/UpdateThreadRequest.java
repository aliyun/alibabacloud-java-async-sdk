// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link UpdateThreadRequest} extends {@link RequestModel}
 *
 * <p>UpdateThreadRequest</p>
 */
public class UpdateThreadRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("threadId")
    private String threadId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("attributes")
    private java.util.Map<String, String> attributes;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("title")
    private String title;

    private UpdateThreadRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.threadId = builder.threadId;
        this.attributes = builder.attributes;
        this.status = builder.status;
        this.title = builder.title;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateThreadRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return threadId
     */
    public String getThreadId() {
        return this.threadId;
    }

    /**
     * @return attributes
     */
    public java.util.Map<String, String> getAttributes() {
        return this.attributes;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    public static final class Builder extends Request.Builder<UpdateThreadRequest, Builder> {
        private String name; 
        private String threadId; 
        private java.util.Map<String, String> attributes; 
        private String status; 
        private String title; 

        private Builder() {
            super();
        } 

        private Builder(UpdateThreadRequest request) {
            super(request);
            this.name = request.name;
            this.threadId = request.threadId;
            this.attributes = request.attributes;
            this.status = request.status;
            this.title = request.title;
        } 

        /**
         * <p>The name of the DataAgent. This parameter is passed in the request path to specify the DataAgent to which the thread belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>order-analysis-agent</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The ID of the thread to be modified. This parameter is passed in the request path and is returned by the CreateThread operation.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-tiirv9-irwdoal8t4rm</p>
         */
        public Builder threadId(String threadId) {
            this.putPathParameter("threadId", threadId);
            this.threadId = threadId;
            return this;
        }

        /**
         * <p>The updated custom attributes of the thread. Both keys and values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;date&quot;:&quot;2026-08&quot;}</p>
         */
        public Builder attributes(java.util.Map<String, String> attributes) {
            this.putBodyParameter("attributes", attributes);
            this.attributes = attributes;
            return this;
        }

        /**
         * <p>The updated status of the thread. The valid values are the same as those of the status response parameter. For example, you can set this parameter to archived to archive the thread.</p>
         * 
         * <strong>example:</strong>
         * <p>archived</p>
         */
        public Builder status(String status) {
            this.putBodyParameter("status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The updated title of the thread.</p>
         * 
         * <strong>example:</strong>
         * <p>Order exception cause analysis</p>
         */
        public Builder title(String title) {
            this.putBodyParameter("title", title);
            this.title = title;
            return this;
        }

        @Override
        public UpdateThreadRequest build() {
            return new UpdateThreadRequest(this);
        } 

    } 

}
