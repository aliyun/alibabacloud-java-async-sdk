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
 * {@link GetLineageInfoParams} extends {@link TeaModel}
 *
 * <p>GetLineageInfoParams</p>
 */
public class GetLineageInfoParams extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("depth")
    private Long depth;

    @com.aliyun.core.annotation.NameInMap("direction")
    private String direction;

    @com.aliyun.core.annotation.NameInMap("id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("idType")
    private String idType;

    @com.aliyun.core.annotation.NameInMap("isColumnLevel")
    private Boolean isColumnLevel;

    @com.aliyun.core.annotation.NameInMap("isTemporary")
    private Boolean isTemporary;

    @com.aliyun.core.annotation.NameInMap("namespace")
    private String namespace;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private GetLineageInfoParams(Builder builder) {
        this.depth = builder.depth;
        this.direction = builder.direction;
        this.id = builder.id;
        this.idType = builder.idType;
        this.isColumnLevel = builder.isColumnLevel;
        this.isTemporary = builder.isTemporary;
        this.namespace = builder.namespace;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLineageInfoParams create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return depth
     */
    public Long getDepth() {
        return this.depth;
    }

    /**
     * @return direction
     */
    public String getDirection() {
        return this.direction;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return idType
     */
    public String getIdType() {
        return this.idType;
    }

    /**
     * @return isColumnLevel
     */
    public Boolean getIsColumnLevel() {
        return this.isColumnLevel;
    }

    /**
     * @return isTemporary
     */
    public Boolean getIsTemporary() {
        return this.isTemporary;
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder {
        private Long depth; 
        private String direction; 
        private String id; 
        private String idType; 
        private Boolean isColumnLevel; 
        private Boolean isTemporary; 
        private String namespace; 
        private String workspace; 

        private Builder() {
        } 

        private Builder(GetLineageInfoParams model) {
            this.depth = model.depth;
            this.direction = model.direction;
            this.id = model.id;
            this.idType = model.idType;
            this.isColumnLevel = model.isColumnLevel;
            this.isTemporary = model.isTemporary;
            this.namespace = model.namespace;
            this.workspace = model.workspace;
        } 

        /**
         * <p>The depth of the data lineage.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder depth(Long depth) {
            this.depth = depth;
            return this;
        }

        /**
         * <p>The direction of the lineage. Valid values:</p>
         * <ul>
         * <li>UPSTREAM: searches for upstream operators.</li>
         * <li>DOWNSTREAM: searches for downstream operators.</li>
         * <li>BOTH: searches for both upstream and downstream operators.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Both</p>
         */
        public Builder direction(String direction) {
            this.direction = direction;
            return this;
        }

        /**
         * <p>The job ID or the table ID. You can call the ListJobs operation to obtain the job ID or call the ListTables operation to obtain the table ID.</p>
         * 
         * <strong>example:</strong>
         * <p>664cc64d-5dea-4ad3-9ee4-8432a874****</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The data type of the job or table. If the id parameter is set to the job ID, the value of this parameter is the data type of the job. If the id parameter is set to the table ID, the value of this parameter is the data type of the table.</p>
         * 
         * <strong>example:</strong>
         * <p>JOB</p>
         */
        public Builder idType(String idType) {
            this.idType = idType;
            return this;
        }

        /**
         * <p>The lineage type. The value true indicates a field-level lineage. The value false indicates a table-level lineage.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isColumnLevel(Boolean isColumnLevel) {
            this.isColumnLevel = isColumnLevel;
            return this;
        }

        /**
         * <p>Indicates whether the table was a temporary table.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isTemporary(Boolean isTemporary) {
            this.isTemporary = isTemporary;
            return this;
        }

        /**
         * <p>The name of the namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>default-namespace</p>
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>a14bd5d90a****</p>
         */
        public Builder workspace(String workspace) {
            this.workspace = workspace;
            return this;
        }

        public GetLineageInfoParams build() {
            return new GetLineageInfoParams(this);
        } 

    } 

}
