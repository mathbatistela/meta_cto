from rest_framework import viewsets
from rest_framework.decorators import action
from rest_framework.response import Response
from .models import Feature
from .serializers import FeatureSerializer

class FeatureViewSet(viewsets.ModelViewSet):
    queryset = Feature.objects.all()
    serializer_class = FeatureSerializer
    
    @action(detail=True, methods=['post'])
    def upvote(self, request, pk=None):
        feature = self.get_object()
        feature.upvotes += 1
        feature.save()
        serializer = self.get_serializer(feature)
        return Response(serializer.data)
