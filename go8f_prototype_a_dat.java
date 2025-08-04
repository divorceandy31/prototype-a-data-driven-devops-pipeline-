import java.util.ArrayList;
import java.util.List;

public class Go8FPrototypeADat {

    // Data model for DevOps pipeline
    public static class Pipeline {
        private String id;
        private String name;
        private String status;
        private List<String> stages;

        public Pipeline(String id, String name, String status, List<String> stages) {
            this.id = id;
            this.name = name;
            this.status = status;
            this.stages = stages;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getStatus() {
            return status;
        }

        public List<String> getStages() {
            return stages;
        }
    }

    // API specification for DevOps pipeline monitor
    public interface DevOpsPipelineMonitorAPI {
        // Get all pipelines
        List<Pipeline> getPipelines();

        // Get pipeline by ID
        Pipeline getPipeline(String id);

        // Create new pipeline
        void createPipeline(Pipeline pipeline);

        // Update pipeline status
        void updatePipelineStatus(String id, String status);

        // Delete pipeline
        void deletePipeline(String id);

        // Get all pipeline stages
        List<String> getPipelineStages(String pipelineId);

        // Add new stage to pipeline
        void addPipelineStage(String pipelineId, String stage);

        // Remove stage from pipeline
        void removePipelineStage(String pipelineId, String stage);
    }

    // In-memory data store for pipelines
    public static class InMemoryPipelineStore implements DevOpsPipelineMonitorAPI {
        private List<Pipeline> pipelines;

        public InMemoryPipelineStore() {
            this.pipelines = new ArrayList<>();
        }

        @Override
        public List<Pipeline> getPipelines() {
            return pipelines;
        }

        @Override
        public Pipeline getPipeline(String id) {
            for (Pipeline pipeline : pipelines) {
                if (pipeline.id.equals(id)) {
                    return pipeline;
                }
            }
            return null;
        }

        @Override
        public void createPipeline(Pipeline pipeline) {
            pipelines.add(pipeline);
        }

        @Override
        public void updatePipelineStatus(String id, String status) {
            for (Pipeline pipeline : pipelines) {
                if (pipeline.id.equals(id)) {
                    pipeline.status = status;
                    return;
                }
            }
        }

        @Override
        public void deletePipeline(String id) {
            pipelines.removeIf(pipeline -> pipeline.id.equals(id));
        }

        @Override
        public List<String> getPipelineStages(String pipelineId) {
            for (Pipeline pipeline : pipelines) {
                if (pipeline.id.equals(pipelineId)) {
                    return pipeline.stages;
                }
            }
            return new ArrayList<>();
        }

        @Override
        public void addPipelineStage(String pipelineId, String stage) {
            for (Pipeline pipeline : pipelines) {
                if (pipeline.id.equals(pipelineId)) {
                    pipeline.stages.add(stage);
                    return;
                }
            }
        }

        @Override
        public void removePipelineStage(String pipelineId, String stage) {
            for (Pipeline pipeline : pipelines) {
                if (pipeline.id.equals(pipelineId)) {
                    pipeline.stages.remove(stage);
                    return;
                }
            }
        }
    }

    public static void main(String[] args) {
        InMemoryPipelineStore store = new InMemoryPipelineStore();

        // Create pipeline
        Pipeline pipeline = new Pipeline("pipeline-1", "My Pipeline", "active", new ArrayList<>());
        store.createPipeline(pipeline);

        // Add stages to pipeline
        store.addPipelineStage("pipeline-1", "stage-1");
        store.addPipelineStage("pipeline-1", "stage-2");

        // Update pipeline status
        store.updatePipelineStatus("pipeline-1", "inactive");

        // Get pipeline details
        Pipeline retrievedPipeline = store.getPipeline("pipeline-1");
        System.out.println("Pipeline ID: " + retrievedPipeline.getId());
        System.out.println("Pipeline Name: " + retrievedPipeline.getName());
        System.out.println("Pipeline Status: " + retrievedPipeline.getStatus());
        System.out.println("Pipeline Stages: " + retrievedPipeline.getStages());
    }
}