// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.openagent20260801.models;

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
 * {@link FinishAttachmentsUploadTaskRequest} extends {@link RequestModel}
 *
 * <p>FinishAttachmentsUploadTaskRequest</p>
 */
public class FinishAttachmentsUploadTaskRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("sessionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sessionId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("fileId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String fileId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("fileExtension")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 32, minLength = 1)
    private String fileExtension;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sourceName")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 1024, minLength = 1)
    private String sourceName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("workspacePath")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 1024, minLength = 1)
    private String workspacePath;

    private FinishAttachmentsUploadTaskRequest(Builder builder) {
        super(builder);
        this.sessionId = builder.sessionId;
        this.fileId = builder.fileId;
        this.fileExtension = builder.fileExtension;
        this.sourceName = builder.sourceName;
        this.workspacePath = builder.workspacePath;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static FinishAttachmentsUploadTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    /**
     * @return fileId
     */
    public String getFileId() {
        return this.fileId;
    }

    /**
     * @return fileExtension
     */
    public String getFileExtension() {
        return this.fileExtension;
    }

    /**
     * @return sourceName
     */
    public String getSourceName() {
        return this.sourceName;
    }

    /**
     * @return workspacePath
     */
    public String getWorkspacePath() {
        return this.workspacePath;
    }

    public static final class Builder extends Request.Builder<FinishAttachmentsUploadTaskRequest, Builder> {
        private String sessionId; 
        private String fileId; 
        private String fileExtension; 
        private String sourceName; 
        private String workspacePath; 

        private Builder() {
            super();
        } 

        private Builder(FinishAttachmentsUploadTaskRequest request) {
            super(request);
            this.sessionId = request.sessionId;
            this.fileId = request.fileId;
            this.fileExtension = request.fileExtension;
            this.sourceName = request.sourceName;
            this.workspacePath = request.workspacePath;
        } 

        /**
         * <p>The session ID. You can obtain it by calling CreateSession or ListSessions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>session_example_001</p>
         */
        public Builder sessionId(String sessionId) {
            this.putPathParameter("sessionId", sessionId);
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>The attachment file ID. This ID is returned by the upload task creation operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>att_12345678</p>
         */
        public Builder fileId(String fileId) {
            this.putPathParameter("fileId", fileId);
            this.fileId = fileId;
            return this;
        }

        /**
         * <p>The lowercase file name extension without a leading dot. This value must be the same as the one specified when the upload task is created.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>md</p>
         */
        public Builder fileExtension(String fileExtension) {
            this.putBodyParameter("fileExtension", fileExtension);
            this.fileExtension = fileExtension;
            return this;
        }

        /**
         * <p>The original file name. Include the file extension.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>report.md</p>
         */
        public Builder sourceName(String sourceName) {
            this.putBodyParameter("sourceName", sourceName);
            this.sourceName = sourceName;
            return this;
        }

        /**
         * <p>The relative path of the file in the session workspace. This value must be the same as the workspacePath returned when the upload task is created.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>source/att_12345678.md</p>
         */
        public Builder workspacePath(String workspacePath) {
            this.putBodyParameter("workspacePath", workspacePath);
            this.workspacePath = workspacePath;
            return this;
        }

        @Override
        public FinishAttachmentsUploadTaskRequest build() {
            return new FinishAttachmentsUploadTaskRequest(this);
        } 

    } 

}
