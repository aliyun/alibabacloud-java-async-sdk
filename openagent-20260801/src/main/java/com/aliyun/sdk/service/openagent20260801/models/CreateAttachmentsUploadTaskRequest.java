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
 * {@link CreateAttachmentsUploadTaskRequest} extends {@link RequestModel}
 *
 * <p>CreateAttachmentsUploadTaskRequest</p>
 */
public class CreateAttachmentsUploadTaskRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("sessionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sessionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("fileExtension")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 32, minLength = 1)
    private String fileExtension;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sourceName")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 1024, minLength = 1)
    private String sourceName;

    private CreateAttachmentsUploadTaskRequest(Builder builder) {
        super(builder);
        this.sessionId = builder.sessionId;
        this.fileExtension = builder.fileExtension;
        this.sourceName = builder.sourceName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAttachmentsUploadTaskRequest create() {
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

    public static final class Builder extends Request.Builder<CreateAttachmentsUploadTaskRequest, Builder> {
        private String sessionId; 
        private String fileExtension; 
        private String sourceName; 

        private Builder() {
            super();
        } 

        private Builder(CreateAttachmentsUploadTaskRequest request) {
            super(request);
            this.sessionId = request.sessionId;
            this.fileExtension = request.fileExtension;
            this.sourceName = request.sourceName;
        } 

        /**
         * <p>The session ID. You can obtain the ID by calling CreateSession or ListSessions.</p>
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
         * <p>The lowercase file name extension without a leading dot. Supported image formats include jpg, jpeg, png, bmp, and webp. Supported document and compressed archive formats include md, markdown, pdf, doc, docx, dot, dotx, docm, dotm, rtf, odt, xls, xlsx, xlsm, csv, tsv, ppt, pptx, potx, pptm, potm, ppsm, zip, tar, gz, tgz, bz2, and xz. The actual supported formats are subject to the server-side limits. If the format is not allowed, HTTP 400 (InvalidParameter.FileExtensionNotAllowed) is returned.</p>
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
         * <p>The original file name. We recommend that you include the file extension.</p>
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

        @Override
        public CreateAttachmentsUploadTaskRequest build() {
            return new CreateAttachmentsUploadTaskRequest(this);
        } 

    } 

}
