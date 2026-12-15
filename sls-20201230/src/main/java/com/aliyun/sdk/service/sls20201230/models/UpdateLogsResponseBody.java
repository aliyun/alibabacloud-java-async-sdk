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
 * {@link UpdateLogsResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateLogsResponseBody</p>
 */
public class UpdateLogsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("affectedRows")
    private Integer affectedRows;

    private UpdateLogsResponseBody(Builder builder) {
        this.affectedRows = builder.affectedRows;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateLogsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return affectedRows
     */
    public Integer getAffectedRows() {
        return this.affectedRows;
    }

    public static final class Builder {
        private Integer affectedRows; 

        private Builder() {
        } 

        private Builder(UpdateLogsResponseBody model) {
            this.affectedRows = model.affectedRows;
        } 

        /**
         * <p>The number of updated log rows.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder affectedRows(Integer affectedRows) {
            this.affectedRows = affectedRows;
            return this;
        }

        public UpdateLogsResponseBody build() {
            return new UpdateLogsResponseBody(this);
        } 

    } 

}
