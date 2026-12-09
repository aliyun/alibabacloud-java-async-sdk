// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hbr20170908.models;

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
 * {@link DescribeBackupJobs2Request} extends {@link RequestModel}
 *
 * <p>DescribeBackupJobs2Request</p>
 */
public class DescribeBackupJobs2Request extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Edition")
    private String edition;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Filters")
    private java.util.List<Filters> filters;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SortDirection")
    private String sortDirection;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceType")
    private String sourceType;

    private DescribeBackupJobs2Request(Builder builder) {
        super(builder);
        this.edition = builder.edition;
        this.filters = builder.filters;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.sortDirection = builder.sortDirection;
        this.sourceType = builder.sourceType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeBackupJobs2Request create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return edition
     */
    public String getEdition() {
        return this.edition;
    }

    /**
     * @return filters
     */
    public java.util.List<Filters> getFilters() {
        return this.filters;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return sortDirection
     */
    public String getSortDirection() {
        return this.sortDirection;
    }

    /**
     * @return sourceType
     */
    public String getSourceType() {
        return this.sourceType;
    }

    public static final class Builder extends Request.Builder<DescribeBackupJobs2Request, Builder> {
        private String edition; 
        private java.util.List<Filters> filters; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String sortDirection; 
        private String sourceType; 

        private Builder() {
            super();
        } 

        private Builder(DescribeBackupJobs2Request request) {
            super(request);
            this.edition = request.edition;
            this.filters = request.filters;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.sortDirection = request.sortDirection;
            this.sourceType = request.sourceType;
        } 

        /**
         * <p>The edition type. Valid values: BASIC and STANDARD. Default value: STANDARD.</p>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        public Builder edition(String edition) {
            this.putQueryParameter("Edition", edition);
            this.edition = edition;
            return this;
        }

        /**
         * <p>The key-value pairs in the query filter.</p>
         */
        public Builder filters(java.util.List<Filters> filters) {
            this.putQueryParameter("Filters", filters);
            this.filters = filters;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page. Minimum value: 1. Maximum value: 99. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The sort direction. Valid values:</p>
         * <ul>
         * <li><strong>ASCEND</strong>: Ascending order.</li>
         * <li><strong>DESCEND</strong>: Descending order. This is the default value.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DESCEND</p>
         */
        public Builder sortDirection(String sortDirection) {
            this.putQueryParameter("SortDirection", sortDirection);
            this.sortDirection = sortDirection;
            return this;
        }

        /**
         * <p>The data source type. Valid values:</p>
         * <ul>
         * <li><strong>ECS_FILE</strong>: ECS File Backup.</li>
         * <li><strong>OSS</strong>: Alibaba Cloud OSS.</li>
         * <li><strong>NAS</strong>: Alibaba Cloud NAS.</li>
         * <li><strong>OTS</strong>: Alibaba Cloud OTS.</li>
         * <li><strong>UDM_ECS</strong>: ECS instances.</li>
         * <li><strong>UDM_ECS_DISK</strong>: Cloud disk backup sub-nodes for ECS instance backups.</li>
         * <li><strong>COMMON_NAS</strong>: General NAS data sources, including archive NAS data sources and on-premises NAS data sources. You must use the Values parameter of Filters to specify the data source type.</li>
         * <li><strong>File</strong>: On-premises File Backup.</li>
         * <li><strong>SYNC</strong>: Data synchronization.</li>
         * <li><strong>COMMON_FILE_SYSTEM</strong>: CPFS backup with agents.</li>
         * <li><strong>CPFS</strong>: Agentless CPFS backup.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ECS_FILE</p>
         */
        public Builder sourceType(String sourceType) {
            this.putQueryParameter("SourceType", sourceType);
            this.sourceType = sourceType;
            return this;
        }

        @Override
        public DescribeBackupJobs2Request build() {
            return new DescribeBackupJobs2Request(this);
        } 

    } 

    /**
     * 
     * {@link DescribeBackupJobs2Request} extends {@link TeaModel}
     *
     * <p>DescribeBackupJobs2Request</p>
     */
    public static class Filters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private String operator;

        @com.aliyun.core.annotation.NameInMap("Values")
        private java.util.List<String> values;

        private Filters(Builder builder) {
            this.key = builder.key;
            this.operator = builder.operator;
            this.values = builder.values;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Filters create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return operator
         */
        public String getOperator() {
            return this.operator;
        }

        /**
         * @return values
         */
        public java.util.List<String> getValues() {
            return this.values;
        }

        public static final class Builder {
            private String key; 
            private String operator; 
            private java.util.List<String> values; 

            private Builder() {
            } 

            private Builder(Filters model) {
                this.key = model.key;
                this.operator = model.operator;
                this.values = model.values;
            } 

            /**
             * <p>The key in the query filter. Valid values:</p>
             * <ul>
             * <li><strong>RegionId</strong>: The region ID.</li>
             * <li><strong>PlanId</strong>: The backup plan ID.</li>
             * <li><strong>JobId</strong>: The backup job ID.</li>
             * <li><strong>VaultId</strong>: The vault ID.</li>
             * <li><strong>InstanceId</strong>: The ECS instance ID.</li>
             * <li><strong>Bucket</strong>: The OSS bucket name.</li>
             * <li><strong>FileSystemId</strong>: The file system ID.</li>
             * <li><strong>Status</strong>: The job status.</li>
             * <li><strong>CreatedTime</strong>: The start time of the job.</li>
             * <li><strong>CompleteTime</strong>: The end time of the job.</li>
             * <li><strong>InstanceName</strong>: The Tablestore instance name.</li>
             * <li><strong>BackupType</strong>: The backup job type. This parameter is required only when SourceType is set to COMMON_NAS.</li>
             * <li><strong>ParentId</strong>: The ID of the parent job. This parameter is required when you query subtasks. For example, when SourceType is set to UDM_ECS_DISK, you must specify the ID of a UDM_ECS job.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>VaultId</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The matching mode. Default value: IN. This parameter specifies the matching operator for the key and value in the filter. Valid values:</p>
             * <ul>
             * <li><strong>EQUAL</strong>: Equal to.</li>
             * <li><strong>NOT_EQUAL</strong>: Not equal to.</li>
             * <li><strong>GREATER_THAN</strong>: Greater than.</li>
             * <li><strong>GREATER_THAN_OR_EQUAL</strong>: Greater than or equal to.</li>
             * <li><strong>LESS_THAN</strong>: Less than.</li>
             * <li><strong>LESS_THAN_OR_EQUAL</strong>: Less than or equal to.</li>
             * <li><strong>BETWEEN</strong>: Between. The value is a JSON array in the <code>[lower bound, upper bound]</code> format.</li>
             * <li><strong>IN</strong>: In. The value is an array.</li>
             * </ul>
             * <blockquote>
             * <p>When you use <strong>CompleteTime</strong> as the key, the IN operator is not supported.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>IN</p>
             */
            public Builder operator(String operator) {
                this.operator = operator;
                return this;
            }

            /**
             * <p>The values of the query filter.</p>
             */
            public Builder values(java.util.List<String> values) {
                this.values = values;
                return this;
            }

            public Filters build() {
                return new Filters(this);
            } 

        } 

    }
}
