// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link ReportSyntheticFileUploadedRequest} extends {@link RequestModel}
 *
 * <p>ReportSyntheticFileUploadedRequest</p>
 */
public class ReportSyntheticFileUploadedRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FileName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String fileName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FileType")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer fileType;

    private ReportSyntheticFileUploadedRequest(Builder builder) {
        super(builder);
        this.fileName = builder.fileName;
        this.fileType = builder.fileType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ReportSyntheticFileUploadedRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fileName
     */
    public String getFileName() {
        return this.fileName;
    }

    /**
     * @return fileType
     */
    public Integer getFileType() {
        return this.fileType;
    }

    public static final class Builder extends Request.Builder<ReportSyntheticFileUploadedRequest, Builder> {
        private String fileName; 
        private Integer fileType; 

        private Builder() {
            super();
        } 

        private Builder(ReportSyntheticFileUploadedRequest request) {
            super(request);
            this.fileName = request.fileName;
            this.fileType = request.fileType;
        } 

        /**
         * <p>The <code>fileName</code> returned when you obtain the upload URL for the site monitoring file. Pass this value exactly as returned after the upload is complete. You must call this operation within 15 minutes after the file name is generated.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ca-cert_41ab6cc3-f229-48ea-91b1-3e35a90fefb0_1797984000000</p>
         */
        public Builder fileName(String fileName) {
            this.putQueryParameter("FileName", fileName);
            this.fileName = fileName;
            return this;
        }

        /**
         * <p>The type code of the site monitoring file. Set this parameter to <code>1</code> when you report a CA certificate file.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder fileType(Integer fileType) {
            this.putQueryParameter("FileType", fileType);
            this.fileType = fileType;
            return this;
        }

        @Override
        public ReportSyntheticFileUploadedRequest build() {
            return new ReportSyntheticFileUploadedRequest(this);
        } 

    } 

}
