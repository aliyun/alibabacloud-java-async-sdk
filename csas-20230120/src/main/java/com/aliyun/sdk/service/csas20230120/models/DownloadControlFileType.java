// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.csas20230120.models;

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
 * {@link DownloadControlFileType} extends {@link TeaModel}
 *
 * <p>DownloadControlFileType</p>
 */
public class DownloadControlFileType extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Category")
    private String category;

    @com.aliyun.core.annotation.NameInMap("FileId")
    private String fileId;

    @com.aliyun.core.annotation.NameInMap("Format")
    private String format;

    private DownloadControlFileType(Builder builder) {
        this.category = builder.category;
        this.fileId = builder.fileId;
        this.format = builder.format;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DownloadControlFileType create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return category
     */
    public String getCategory() {
        return this.category;
    }

    /**
     * @return fileId
     */
    public String getFileId() {
        return this.fileId;
    }

    /**
     * @return format
     */
    public String getFormat() {
        return this.format;
    }

    public static final class Builder {
        private String category; 
        private String fileId; 
        private String format; 

        private Builder() {
        } 

        private Builder(DownloadControlFileType model) {
            this.category = model.category;
            this.fileId = model.fileId;
            this.format = model.format;
        } 

        /**
         * Category.
         */
        public Builder category(String category) {
            this.category = category;
            return this;
        }

        /**
         * FileId.
         */
        public Builder fileId(String fileId) {
            this.fileId = fileId;
            return this;
        }

        /**
         * Format.
         */
        public Builder format(String format) {
            this.format = format;
            return this;
        }

        public DownloadControlFileType build() {
            return new DownloadControlFileType(this);
        } 

    } 

}
