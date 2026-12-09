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
 * {@link UpdateJobContext} extends {@link TeaModel}
 *
 * <p>UpdateJobContext</p>
 */
public class UpdateJobContext extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("UpdateJobFields")
    private java.util.List<UpdateJobField> updateJobFields;

    private UpdateJobContext(Builder builder) {
        this.updateJobFields = builder.updateJobFields;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateJobContext create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return updateJobFields
     */
    public java.util.List<UpdateJobField> getUpdateJobFields() {
        return this.updateJobFields;
    }

    public static final class Builder {
        private java.util.List<UpdateJobField> updateJobFields; 

        private Builder() {
        } 

        private Builder(UpdateJobContext model) {
            this.updateJobFields = model.updateJobFields;
        } 

        /**
         * <p>The array of UpdateJob asynchronous operation records. Only the most recent record of each operation type is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>[
         *     {
         *         &quot;Status&quot;: &quot;Succeeded&quot;,
         *         &quot;Field&quot;: &quot;HotReplace&quot;,
         *         &quot;OperationId&quot;: &quot;operxxx&quot;,
         *         &quot;ReasonMessage&quot;: &quot;&quot;,
         *         &quot;ExpectedValue&quot;: &quot;[&quot;dlcxxx-master-0&quot;,&quot;dlcxxx-worker-0&quot;]&quot;,
         *         &quot;ReasonCode&quot;: &quot;Completed&quot;
         *     }
         * ]</p>
         */
        public Builder updateJobFields(java.util.List<UpdateJobField> updateJobFields) {
            this.updateJobFields = updateJobFields;
            return this;
        }

        public UpdateJobContext build() {
            return new UpdateJobContext(this);
        } 

    } 

}
