// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link DataDiffsValue} extends {@link TeaModel}
 *
 * <p>DataDiffsValue</p>
 */
public class DataDiffsValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("path")
    private String path;

    @com.aliyun.core.annotation.NameInMap("diff")
    private String diff;

    @com.aliyun.core.annotation.NameInMap("originalContent")
    private String originalContent;

    @com.aliyun.core.annotation.NameInMap("changedContent")
    private String changedContent;

    private DataDiffsValue(Builder builder) {
        this.path = builder.path;
        this.diff = builder.diff;
        this.originalContent = builder.originalContent;
        this.changedContent = builder.changedContent;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DataDiffsValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return path
     */
    public String getPath() {
        return this.path;
    }

    /**
     * @return diff
     */
    public String getDiff() {
        return this.diff;
    }

    /**
     * @return originalContent
     */
    public String getOriginalContent() {
        return this.originalContent;
    }

    /**
     * @return changedContent
     */
    public String getChangedContent() {
        return this.changedContent;
    }

    public static final class Builder {
        private String path; 
        private String diff; 
        private String originalContent; 
        private String changedContent; 

        private Builder() {
        } 

        private Builder(DataDiffsValue model) {
            this.path = model.path;
            this.diff = model.diff;
            this.originalContent = model.originalContent;
            this.changedContent = model.changedContent;
        } 

        /**
         * <p>The file path.</p>
         * 
         * <strong>example:</strong>
         * <p>sql/my_job.sql</p>
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * <p>The diff content.</p>
         * 
         * <strong>example:</strong>
         * <p>@@ -1 +1 @@
         * -SELECT * FROM source_table
         * +SELECT id, name FROM source_table</p>
         */
        public Builder diff(String diff) {
            this.diff = diff;
            return this;
        }

        /**
         * <p>The original content.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT * FROM source_table</p>
         */
        public Builder originalContent(String originalContent) {
            this.originalContent = originalContent;
            return this;
        }

        /**
         * <p>The changed content.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT id, name FROM source_table</p>
         */
        public Builder changedContent(String changedContent) {
            this.changedContent = changedContent;
            return this;
        }

        public DataDiffsValue build() {
            return new DataDiffsValue(this);
        } 

    } 

}
