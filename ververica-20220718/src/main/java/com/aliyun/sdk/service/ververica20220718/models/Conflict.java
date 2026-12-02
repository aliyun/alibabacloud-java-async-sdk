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
 * {@link Conflict} extends {@link TeaModel}
 *
 * <p>Conflict</p>
 */
public class Conflict extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("conflictContent")
    private String conflictContent;

    @com.aliyun.core.annotation.NameInMap("path")
    private String path;

    private Conflict(Builder builder) {
        this.conflictContent = builder.conflictContent;
        this.path = builder.path;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Conflict create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return conflictContent
     */
    public String getConflictContent() {
        return this.conflictContent;
    }

    /**
     * @return path
     */
    public String getPath() {
        return this.path;
    }

    public static final class Builder {
        private String conflictContent; 
        private String path; 

        private Builder() {
        } 

        private Builder(Conflict model) {
            this.conflictContent = model.conflictContent;
            this.path = model.path;
        } 

        /**
         * <p>The content of the conflict file.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT id, name FROM source_table</p>
         */
        public Builder conflictContent(String conflictContent) {
            this.conflictContent = conflictContent;
            return this;
        }

        /**
         * <p>The path of the conflict file.</p>
         * 
         * <strong>example:</strong>
         * <p>sql/my_job.sql</p>
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        public Conflict build() {
            return new Conflict(this);
        } 

    } 

}
